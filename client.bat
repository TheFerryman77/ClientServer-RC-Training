@echo off


REM ==========================================================================================

set SCRIPT_DIR=%~dp0

set "JAVA=%JAVA_HOME%\bin\java.exe"

set "JAR=%SCRIPT_DIR%\{jar}"


REM ==========================================================================================

if NOT DEFINED JAVA_HOME (
    echo Variable 'JAVA_HOME' is not set!
    exit /b 1
)


REM ==========================================================================================

%JAVA% -jar %JAR%   
		
