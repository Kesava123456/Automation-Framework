@echo off
powershell.exe -NoProfile -NonInteractive -File "%~dp0Run-AllChrome.ps1" %*
set "result=%ERRORLEVEL%"
if not defined CI pause
exit /b %result%
