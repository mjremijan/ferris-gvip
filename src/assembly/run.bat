@echo off
setlocal
set "SCRIPT_DIR=%~dp0"
set "JAR_PATH=%SCRIPT_DIR%\gvip-0.1.0-SNAPSHOT-all.jar"

if not exist "%JAR_PATH%" (
    echo ERROR: "%JAR_PATH%" not found
    exit
)

D:\Development\java\zulu25.34.17-ca-jdk25.0.3-win_x64\bin\java -jar "%JAR_PATH%"
pause
