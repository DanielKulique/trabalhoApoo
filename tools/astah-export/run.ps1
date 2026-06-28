param(
    [string]$AstahHome = "C:\Program Files\astah-UML",
    [string]$DiagramasDir = "..\..\diagramas",
    [string]$OutputAsta = "..\..\astah\trabalhoApoo.asta"
)

$ErrorActionPreference = "Stop"

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptDir

$srcDir = Join-Path $scriptDir "src"
$outDir = Join-Path $scriptDir "out"
if (!(Test-Path $outDir)) {
    New-Item -ItemType Directory -Path $outDir -Force | Out-Null
}

$astahApiJar = Join-Path $AstahHome "astah-api.jar"
$astahUmlJar = Join-Path $AstahHome "astah-uml.jar"
$astahProJar = Join-Path $AstahHome "astah-pro.jar"
$libPath = Join-Path $AstahHome "lib\rlm"
$astahJavaExe = Join-Path $AstahHome "jre\bin\java.exe"

if (!(Test-Path $astahApiJar)) { throw "astah-api.jar not found in $AstahHome" }
if (!(Test-Path $astahUmlJar) -and !(Test-Path $astahProJar)) {
    throw "Neither astah-uml.jar nor astah-pro.jar found in $AstahHome"
}

$runtimeAstahJar = if (Test-Path $astahUmlJar) { $astahUmlJar } else { $astahProJar }
$compileCp = "$astahApiJar;$runtimeAstahJar"
$runCp = "$outDir;$astahApiJar;$runtimeAstahJar"
$javaCmd = if (Test-Path $astahJavaExe) { $astahJavaExe } else { "java" }

Write-Host "Compiling importer..."
javac -encoding UTF-8 -classpath $compileCp -d $outDir (Join-Path $srcDir "AstahMarkdownImporter.java")
if ($LASTEXITCODE -ne 0) {
    throw "Compilation failed with exit code $LASTEXITCODE"
}

$diagramasFull = [System.IO.Path]::GetFullPath((Join-Path $scriptDir $DiagramasDir))
$outputFull = [System.IO.Path]::GetFullPath((Join-Path $scriptDir $OutputAsta))
$outputParent = Split-Path -Parent $outputFull
if (!(Test-Path $outputParent)) {
    New-Item -ItemType Directory -Path $outputParent -Force | Out-Null
}

Write-Host "Generating .asta from markdown diagrams..."
& $javaCmd "-Djava.library.path=$libPath" -classpath $runCp AstahMarkdownImporter $diagramasFull $outputFull
if ($LASTEXITCODE -ne 0) {
    throw "Astah importer execution failed with exit code $LASTEXITCODE"
}

Write-Host "Done: $outputFull"
