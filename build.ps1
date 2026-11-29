$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem Abdullah,Hamza,Masroor,tests -Recurse -Filter *.java | ForEach-Object FullName
javac --release 17 -d out $sources
if ($LASTEXITCODE -ne 0) { throw 'Compilation failed' }
