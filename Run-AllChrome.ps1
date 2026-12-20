param([switch]$Headless)

$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
try {
    Write-Host 'Starting Maven and all Chrome tests. Browser windows open after compilation.'
    $mode = $Headless.IsPresent.ToString().ToLowerInvariant()
    & .\mvnw.cmd -B clean test '-Dsuite=.*' '-Dbrowser=chrome' "-Dheadless=$mode" '-Dthreads=1' '-Denv=qa'
    $result = $LASTEXITCODE
    if (Test-Path 'target/extent/index.html') {
        Write-Host "Report: $PSScriptRoot\target\extent\index.html"
    }
} finally {
    Pop-Location
}
exit $result
