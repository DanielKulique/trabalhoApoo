import java.awt.geom.Point2D;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.change_vision.jude.api.inf.AstahAPI;
import com.change_vision.jude.api.inf.editor.ActivityDiagramEditor;
import com.change_vision.jude.api.inf.editor.BasicModelEditor;
import com.change_vision.jude.api.inf.editor.ClassDiagramEditor;
import com.change_vision.jude.api.inf.editor.IDiagramEditorFactory;
import com.change_vision.jude.api.inf.editor.ModelEditorFactory;
import com.change_vision.jude.api.inf.editor.SequenceDiagramEditor;
import com.change_vision.jude.api.inf.editor.StateMachineDiagramEditor;
import com.change_vision.jude.api.inf.editor.TransactionManager;
import com.change_vision.jude.api.inf.editor.UseCaseDiagramEditor;
import com.change_vision.jude.api.inf.editor.UseCaseModelEditor;
import com.change_vision.jude.api.inf.model.IAssociation;
import com.change_vision.jude.api.inf.model.IClass;
import com.change_vision.jude.api.inf.model.IDependency;
import com.change_vision.jude.api.inf.model.IElement;
import com.change_vision.jude.api.inf.model.IExtend;
import com.change_vision.jude.api.inf.model.IGeneralization;
import com.change_vision.jude.api.inf.model.IInclude;
import com.change_vision.jude.api.inf.model.IModel;
import com.change_vision.jude.api.inf.model.INamedElement;
import com.change_vision.jude.api.inf.model.IPackage;
import com.change_vision.jude.api.inf.model.IUseCase;
import com.change_vision.jude.api.inf.presentation.ILinkPresentation;
import com.change_vision.jude.api.inf.presentation.INodePresentation;
import com.change_vision.jude.api.inf.project.ProjectAccessor;

public class AstahMarkdownImporter {

    private static final Pattern ACTOR_LINE = Pattern.compile("^\\s*actor\\s+\"([^\"]+)\"\\s+as\\s+([A-Za-z0-9_]+).*$");
    private static final Pattern PARTICIPANT_LINE = Pattern.compile("^\\s*(actor|participant)\\s+\"([^\"]+)\"\\s+as\\s+([A-Za-z0-9_]+).*$");
    private static final Pattern USECASE_LINE = Pattern.compile("^\\s*usecase\\s+\"([^\"]+)\"\\s+as\\s+([A-Za-z0-9_]+).*$");
    private static final Pattern REL_LINE = Pattern.compile("^\\s*([A-Za-z0-9_]+)(?:\\s+\"[^\"]+\")?\\s+([*o]?--|<\\|--|-->|\\.\\.>)\\s+(?:\"[^\"]+\"\\s+)?([A-Za-z0-9_]+)(?:\\s*:\\s*(.*))?$");
    private static final Pattern MSG_LINE = Pattern.compile("^\\s*([A-Za-z0-9_]+)\\s*[-.]*>\\s*([A-Za-z0-9_]+)\\s*:\\s*(.+)$");
    private static final Pattern TRANS_LINE = Pattern.compile("^\\s*([A-Za-z0-9_\\[\\]\\*]+)\\s*-->\\s*([A-Za-z0-9_\\[\\]\\*]+)(?:\\s*:\\s*(.*))?$");
    private static final Pattern CLASS_DECL = Pattern.compile("^\\s*(abstract\\s+class|class|interface|enum)\\s+([A-Za-z0-9_]+).*$");

    private static class DiagramBlock {
        final String sectionTitle;
        final String source;

        DiagramBlock(String sectionTitle, String source) {
            this.sectionTitle = sectionTitle;
            this.source = source;
        }
    }

    private enum DiagramKind {
        USE_CASE,
        SEQUENCE,
        ACTIVITY,
        CLASS,
        STATE
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.out.println("Usage: java AstahMarkdownImporter <diagramasDir> <outputAstaPath>");
            return;
        }

        Path diagramasDir = Paths.get(args[0]).toAbsolutePath().normalize();
        Path outputAsta = Paths.get(args[1]).toAbsolutePath().normalize();

        if (!Files.isDirectory(diagramasDir)) {
            throw new IllegalArgumentException("diagramas directory not found: " + diagramasDir);
        }

        ProjectAccessor projectAccessor = AstahAPI.getAstahAPI().getProjectAccessor();

        try {
            Files.createDirectories(outputAsta.getParent());
            if (Files.exists(outputAsta)) {
                Files.delete(outputAsta);
            }

            projectAccessor.create(outputAsta.toString());
            IModel root = projectAccessor.getProject();

            BasicModelEditor basicModelEditor = ModelEditorFactory.getBasicModelEditor();
            UseCaseModelEditor useCaseModelEditor = ModelEditorFactory.getUseCaseModelEditor();
            IDiagramEditorFactory diagramFactory = projectAccessor.getDiagramEditorFactory();

            List<Path> markdownFiles = new ArrayList<Path>();
            Files.walk(diagramasDir)
                .filter(Files::isRegularFile)
                .filter(p -> p.toString().toLowerCase().endsWith(".md"))
                .forEach(markdownFiles::add);
            Collections.sort(markdownFiles, Comparator.comparing(Path::toString));

            Map<String, IPackage> packageCache = new HashMap<String, IPackage>();
            packageCache.put("", root);

            TransactionManager.beginTransaction();

            for (Path mdPath : markdownFiles) {
                Path relative = diagramasDir.relativize(mdPath);
                Path parent = relative.getParent();
                String packageKey = parent == null ? "" : parent.toString();
                ensurePackageHierarchy(root, basicModelEditor, packageCache, packageKey);

                String fileStem = stripExtension(mdPath.getFileName().toString());
                String filePackageKey = packageKey.isEmpty() ? fileStem : (packageKey + "/" + fileStem);
                IPackage ownerPackage = ensurePackageHierarchy(root, basicModelEditor, packageCache, filePackageKey);
                List<DiagramBlock> blocks = extractPlantUmlBlocks(mdPath);
                if (blocks.isEmpty()) {
                    continue;
                }

                DiagramKind kind = inferKind(relative);
                int idx = 1;
                for (DiagramBlock block : blocks) {
                    String diagramName = fileStem + " - " + block.sectionTitle;
                    if (blocks.size() > 1) {
                        diagramName = diagramName + " (" + idx + ")";
                    }
                    idx++;
                    try {
                        createNativeDiagram(ownerPackage, kind, diagramName, block.source,
                                basicModelEditor, useCaseModelEditor, diagramFactory);
                    } catch (Throwable diagramError) {
                        System.err.println("[WARN] Native conversion failed for diagram: " + diagramName);
                        System.err.println("[WARN] Cause: " + diagramError.getMessage());
                        createFallbackNoteDiagram(ownerPackage, kind, diagramName + " - fallback", block.source, diagramFactory);
                    }
                }
            }

            TransactionManager.endTransaction();
            projectAccessor.save();
            System.out.println("Generated: " + outputAsta);
        } catch (Throwable t) {
            try {
                TransactionManager.abortTransaction();
            } catch (Throwable ignored) {
            }
            throw t;
        } finally {
            projectAccessor.close();
        }
    }

    private static void createFallbackNoteDiagram(IPackage ownerPackage, DiagramKind kind,
            String name, String source, IDiagramEditorFactory factory) throws Exception {
        Point2D p = new Point2D.Double(40.0d, 40.0d);
        switch (kind) {
            case USE_CASE:
                UseCaseDiagramEditor uc = factory.getUseCaseDiagramEditor();
                uc.createUseCaseDiagram(ownerPackage, name);
                uc.createNote(source, p);
                break;
            case SEQUENCE:
                SequenceDiagramEditor seq = factory.getSequenceDiagramEditor();
                seq.createSequenceDiagram(ownerPackage, name);
                seq.createNote(source, p);
                break;
            case ACTIVITY:
                ActivityDiagramEditor act = factory.getActivityDiagramEditor();
                act.createActivityDiagram(ownerPackage, name);
                act.createNote(source, p);
                break;
            case CLASS:
                ClassDiagramEditor cls = factory.getClassDiagramEditor();
                cls.createClassDiagram(ownerPackage, name);
                cls.createNote(source, p);
                break;
            case STATE:
                StateMachineDiagramEditor st = factory.getStateMachineDiagramEditor();
                st.createStatemachineDiagram(ownerPackage, name);
                st.createNote(source, p);
                break;
            default:
                break;
        }
    }

    private static void createNativeDiagram(IPackage ownerPackage, DiagramKind kind, String diagramName,
            String source, BasicModelEditor basicModelEditor, UseCaseModelEditor useCaseModelEditor,
            IDiagramEditorFactory factory) throws Exception {
        switch (kind) {
            case USE_CASE:
                createUseCaseDiagram(ownerPackage, diagramName, source, basicModelEditor, useCaseModelEditor, factory);
                break;
            case CLASS:
                createClassDiagram(ownerPackage, diagramName, source, basicModelEditor, factory);
                break;
            case SEQUENCE:
                createSequenceDiagram(ownerPackage, diagramName, source, factory);
                break;
            case ACTIVITY:
                createActivityDiagram(ownerPackage, diagramName, source, factory);
                break;
            case STATE:
                createStateDiagram(ownerPackage, diagramName, source, factory);
                break;
            default:
                break;
        }
    }

    private static void createUseCaseDiagram(IPackage ownerPackage, String name, String source,
            BasicModelEditor basicModelEditor, UseCaseModelEditor ucModelEditor,
            IDiagramEditorFactory factory) throws Exception {
        UseCaseDiagramEditor editor = factory.getUseCaseDiagramEditor();
        editor.createUseCaseDiagram(ownerPackage, name);

        Map<String, IUseCase> useCases = new LinkedHashMap<String, IUseCase>();
        Map<String, IClass> actors = new LinkedHashMap<String, IClass>();
        Map<String, INamedElement> modelByAlias = new LinkedHashMap<String, INamedElement>();
        Map<String, INodePresentation> presByAlias = new LinkedHashMap<String, INodePresentation>();

        String[] lines = source.split("\\R");
        int actorIndex = 0;
        int useCaseIndex = 0;

        for (String line : lines) {
            Matcher am = ACTOR_LINE.matcher(line);
            if (am.matches()) {
                String display = am.group(1);
                String alias = am.group(2);
                IClass actor = ucModelEditor.createActor(ownerPackage, display);
                INodePresentation p = editor.createNodePresentation(actor,
                        new Point2D.Double(60.0d, 80.0d + actorIndex * 90.0d));
                actorIndex++;
                actors.put(alias, actor);
                modelByAlias.put(alias, actor);
                presByAlias.put(alias, p);
                continue;
            }
            Matcher um = USECASE_LINE.matcher(line);
            if (um.matches()) {
                String display = um.group(1);
                String alias = um.group(2);
                IUseCase uc = ucModelEditor.createUseCase(ownerPackage, display);
                INodePresentation p = editor.createNodePresentation(uc,
                        new Point2D.Double(380.0d, 80.0d + useCaseIndex * 80.0d));
                useCaseIndex++;
                useCases.put(alias, uc);
                modelByAlias.put(alias, uc);
                presByAlias.put(alias, p);
            }
        }

        for (String line : lines) {
            Matcher rm = REL_LINE.matcher(line);
            if (!rm.matches()) {
                continue;
            }
            String left = rm.group(1);
            String op = rm.group(2);
            String right = rm.group(3);
            String label = rm.group(4) == null ? "" : rm.group(4).toLowerCase();

            if (!modelByAlias.containsKey(left) || !modelByAlias.containsKey(right)) {
                continue;
            }

            INodePresentation fromP = presByAlias.get(left);
            INodePresentation toP = presByAlias.get(right);

            if (op.equals("-->") && modelByAlias.get(left) instanceof INamedElement
                    && modelByAlias.get(right) instanceof INamedElement) {
                IDependency dep = basicModelEditor.createDependency(
                        (INamedElement) modelByAlias.get(left),
                        (INamedElement) modelByAlias.get(right),
                        "");
                editor.createLinkPresentation(dep, fromP, toP);
            } else if (label.contains("include") && useCases.containsKey(left) && useCases.containsKey(right)) {
                IInclude include = ucModelEditor.createInclude(useCases.get(left), useCases.get(right), "include");
                editor.createLinkPresentation(include, fromP, toP);
            } else if (label.contains("extend") && useCases.containsKey(left) && useCases.containsKey(right)) {
                IExtend ext = ucModelEditor.createExtend(useCases.get(left), useCases.get(right), "extend");
                editor.createLinkPresentation(ext, fromP, toP);
            }
        }

        editor.createNote(source, new Point2D.Double(40.0d, 520.0d));
    }

    private static void createClassDiagram(IPackage ownerPackage, String name, String source,
            BasicModelEditor basicModelEditor, IDiagramEditorFactory factory) throws Exception {
        ClassDiagramEditor editor = factory.getClassDiagramEditor();
        editor.createClassDiagram(ownerPackage, name);

        Map<String, IClass> classMap = new LinkedHashMap<String, IClass>();
        Map<String, INodePresentation> presMap = new LinkedHashMap<String, INodePresentation>();

        String[] lines = source.split("\\R");
        int idx = 0;
        for (String line : lines) {
            Matcher cm = CLASS_DECL.matcher(line);
            if (!cm.matches()) {
                continue;
            }
            String type = cm.group(1).trim();
            String className = cm.group(2);
            if (classMap.containsKey(className)) {
                continue;
            }

            IClass cls;
            if (type.equals("interface")) {
                cls = basicModelEditor.createInterface(ownerPackage, className);
            } else if (type.equals("enum")) {
                cls = basicModelEditor.createEnumeration(ownerPackage, className);
            } else {
                cls = basicModelEditor.createClass(ownerPackage, className);
                if (type.equals("abstract class")) {
                    ((IElement) cls).addStereotype("abstract");
                }
            }

            double x = 80.0d + (idx % 4) * 260.0d;
            double y = 80.0d + (idx / 4) * 160.0d;
            idx++;
            INodePresentation p = editor.createNodePresentation(cls, new Point2D.Double(x, y));
            classMap.put(className, cls);
            presMap.put(className, p);
        }

        for (String line : lines) {
            Matcher rm = REL_LINE.matcher(line);
            if (!rm.matches()) {
                continue;
            }
            String left = rm.group(1);
            String op = rm.group(2);
            String right = rm.group(3);

            if (!classMap.containsKey(left) || !classMap.containsKey(right)) {
                continue;
            }

            IClass a = classMap.get(left);
            IClass b = classMap.get(right);
            INodePresentation pa = presMap.get(left);
            INodePresentation pb = presMap.get(right);

            if (op.equals("<|--")) {
                IGeneralization g = basicModelEditor.createGeneralization(b, a, "");
                editor.createLinkPresentation(g, pa, pb);
            } else if (op.equals("..>")) {
                IDependency d = basicModelEditor.createDependency(b, a, "");
                editor.createLinkPresentation(d, pb, pa);
            } else {
                IAssociation assoc = basicModelEditor.createAssociation(a, b, "", "", "");
                editor.createLinkPresentation(assoc, pa, pb);
            }
        }

        editor.createNote(source, new Point2D.Double(40.0d, 720.0d));
    }

    private static void createSequenceDiagram(IPackage ownerPackage, String name, String source,
            IDiagramEditorFactory factory) throws Exception {
        SequenceDiagramEditor editor = factory.getSequenceDiagramEditor();
        editor.createSequenceDiagram(ownerPackage, name);

        String[] lines = source.split("\\R");
        Map<String, INodePresentation> lifelines = new LinkedHashMap<String, INodePresentation>();
        int li = 0;
        for (String line : lines) {
            Matcher pm = PARTICIPANT_LINE.matcher(line);
            if (!pm.matches()) {
                continue;
            }
            String display = pm.group(2);
            String alias = pm.group(3);
            INodePresentation ll = editor.createLifeline(display, 80.0d + li * 220.0d);
            lifelines.put(alias, ll);
            li++;
        }

        double y = 120.0d;
        for (String line : lines) {
            Matcher mm = MSG_LINE.matcher(line);
            if (!mm.matches()) {
                continue;
            }
            String from = mm.group(1);
            String to = mm.group(2);
            String msg = mm.group(3).trim();
            if (!lifelines.containsKey(from) || !lifelines.containsKey(to)) {
                continue;
            }
            editor.createMessage(msg, lifelines.get(from), lifelines.get(to), y);
            y += 45.0d;
        }

        editor.createNote(source, new Point2D.Double(40.0d, y + 40.0d));
    }

    private static void createActivityDiagram(IPackage ownerPackage, String name, String source,
            IDiagramEditorFactory factory) throws Exception {
        ActivityDiagramEditor editor = factory.getActivityDiagramEditor();
        editor.createActivityDiagram(ownerPackage, name);

        String[] lines = source.split("\\R");
        INodePresentation prev = null;
        double y = 80.0d;
        String currentLane = "";

        for (String line : lines) {
            String t = line.trim();
            if (t.isEmpty() || t.equals("@startuml") || t.equals("@enduml")) {
                continue;
            }
            if (t.startsWith("|") && t.endsWith("|")) {
                currentLane = t.substring(1, t.length() - 1).trim();
                continue;
            }
            if (t.startsWith("if (") || t.startsWith("else") || t.startsWith("endif")) {
                continue;
            }
            if (t.equals("start")) {
                prev = editor.createInitialNode("start", new Point2D.Double(120.0d, y));
                y += 70.0d;
                continue;
            }
            if (t.equals("stop") || t.equals("end")) {
                INodePresentation end = editor.createFinalNode("end", new Point2D.Double(120.0d, y));
                if (prev != null) {
                    editor.createFlow(prev, end);
                }
                prev = null;
                y += 70.0d;
                continue;
            }
            if (t.startsWith(":")) {
                String text = t;
                if (text.endsWith(";")) {
                    text = text.substring(0, text.length() - 1);
                }
                text = text.substring(1).trim();
                if (!currentLane.isEmpty()) {
                    text = "[" + currentLane + "] " + text;
                }
                INodePresentation action = editor.createAction(text, new Point2D.Double(120.0d, y));
                if (prev != null) {
                    editor.createFlow(prev, action);
                }
                prev = action;
                y += 70.0d;
            }
        }

        editor.createNote(source, new Point2D.Double(420.0d, 80.0d));
    }

    private static void createStateDiagram(IPackage ownerPackage, String name, String source,
            IDiagramEditorFactory factory) throws Exception {
        StateMachineDiagramEditor editor = factory.getStateMachineDiagramEditor();
        editor.createStatemachineDiagram(ownerPackage, name);

        String[] lines = source.split("\\R");

        INodePresentation initial = editor.createInitialPseudostate(null, new Point2D.Double(60.0d, 60.0d));
        INodePresentation finalState = editor.createFinalState(null, new Point2D.Double(780.0d, 60.0d));

        Map<String, INodePresentation> states = new LinkedHashMap<String, INodePresentation>();
        int idx = 0;

        for (String line : lines) {
            Matcher tm = TRANS_LINE.matcher(line);
            if (!tm.matches()) {
                continue;
            }
            String from = tm.group(1);
            String to = tm.group(2);

            if (!from.equals("[*]") && !states.containsKey(from)) {
                double x = 120.0d + (idx % 4) * 180.0d;
                double y = 140.0d + (idx / 4) * 120.0d;
                states.put(from, editor.createState(from, null, new Point2D.Double(x, y)));
                idx++;
            }
            if (!to.equals("[*]") && !states.containsKey(to)) {
                double x = 120.0d + (idx % 4) * 180.0d;
                double y = 140.0d + (idx / 4) * 120.0d;
                states.put(to, editor.createState(to, null, new Point2D.Double(x, y)));
                idx++;
            }
        }

        for (String line : lines) {
            Matcher tm = TRANS_LINE.matcher(line);
            if (!tm.matches()) {
                continue;
            }
            String from = tm.group(1);
            String to = tm.group(2);

            INodePresentation fromP = from.equals("[*]") ? initial : states.get(from);
            INodePresentation toP = to.equals("[*]") ? finalState : states.get(to);
            if (fromP != null && toP != null) {
                editor.createTransition(fromP, toP);
            }
        }

        editor.createNote(source, new Point2D.Double(40.0d, 560.0d));
    }

    private static IPackage ensurePackageHierarchy(IModel root, BasicModelEditor editor,
            Map<String, IPackage> cache, String packageKey) throws Exception {
        if (cache.containsKey(packageKey)) {
            return cache.get(packageKey);
        }

        String normalized = packageKey.replace('\\', '/');
        String[] parts = normalized.split("/");

        IPackage current = root;
        String currentKey = "";
        for (String part : parts) {
            if (part == null || part.trim().isEmpty()) {
                continue;
            }
            currentKey = currentKey.isEmpty() ? part : (currentKey + "/" + part);
            if (cache.containsKey(currentKey)) {
                current = cache.get(currentKey);
                continue;
            }
            current = editor.createPackage(current, part);
            cache.put(currentKey, current);
        }
        cache.put(packageKey, current);
        return current;
    }

    private static DiagramKind inferKind(Path relativePath) {
        String p = relativePath.toString().replace('\\', '/');
        if (p.contains("Visao_de_Caso_de_Uso/Caso_de_Uso")) {
            return DiagramKind.USE_CASE;
        }
        if (p.contains("Visao_de_Caso_de_Uso/Comunicacao") || p.contains("Visao_de_Caso_de_Uso/Sequencia")) {
            return DiagramKind.SEQUENCE;
        }
        if (p.contains("Visao_de_Projeto/Atividades")) {
            return DiagramKind.ACTIVITY;
        }
        if (p.contains("Visao_de_Projeto/Classe")) {
            return DiagramKind.CLASS;
        }
        if (p.contains("Visao_de_Projeto/Estado")) {
            return DiagramKind.STATE;
        }
        return DiagramKind.CLASS;
    }

    private static List<DiagramBlock> extractPlantUmlBlocks(Path mdPath) throws IOException {
        List<String> lines = Files.readAllLines(mdPath, StandardCharsets.UTF_8);
        List<DiagramBlock> blocks = new ArrayList<DiagramBlock>();

        String currentSection = stripExtension(mdPath.getFileName().toString());
        boolean inside = false;
        StringBuilder sb = new StringBuilder();

        for (String line : lines) {
            if (line.startsWith("## ")) {
                currentSection = line.substring(3).trim();
                continue;
            }

            if (!inside && line.trim().equalsIgnoreCase("```plantuml")) {
                inside = true;
                sb.setLength(0);
                continue;
            }

            if (inside && line.trim().equals("```")) {
                inside = false;
                String source = sb.toString().trim();
                if (!source.isEmpty()) {
                    blocks.add(new DiagramBlock(currentSection, source));
                }
                sb.setLength(0);
                continue;
            }

            if (inside) {
                sb.append(line).append(System.lineSeparator());
            }
        }

        return blocks;
    }

    private static String stripExtension(String fileName) {
        int dot = fileName.lastIndexOf('.');
        if (dot <= 0) {
            return fileName;
        }
        return fileName.substring(0, dot);
    }
}
