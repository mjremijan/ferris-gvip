@echo off
setlocal
set "SCRIPT_DIR=%~dp0"
set "JAR_PATH=%SCRIPT_DIR%\gvip-0.1.0-SNAPSHOT-all.jar"

if not exist "%JAR_PATH%" (
    echo ERROR: "%JAR_PATH%" not found
    exit
)

java -jar "%JAR_PATH%"
