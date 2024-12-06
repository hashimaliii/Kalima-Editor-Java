@echo off
setlocal

REM Check for administrative privileges
net session >nul 2>&1
if %errorLevel% neq 0 (
    echo Please run this script with administrative privileges.
    pause
    exit /b 1
)

REM Set the installation directory
set INSTALL_DIR=C:\Program Files\KalimaEditor
set JAR_NAME=KalimaEditor.jar

REM Set paths for the files
set JAR_PATH=%JAR_NAME%
set SQL_PATH=resources\database\createDBQuery.sql
set CONFIG_PATH=config.properties
set LOGS_PATH=resources\log4j2.xml
set LOGS_APP_PATH=logs\application.log


REM Create installation directory
if not exist "%INSTALL_DIR%" mkdir "%INSTALL_DIR%"
if %errorLevel% neq 0 (
    echo Failed to create installation directory.
    pause
    exit /b 1
)

REM Copy JAR file
copy /Y "%JAR_PATH%" "%INSTALL_DIR%"
if %errorLevel% neq 0 (
    echo Failed to copy JAR file.
    pause
    exit /b 1
)

REM Copy SQL file
if not exist "%INSTALL_DIR%\database" mkdir "%INSTALL_DIR%\database"
copy /Y "%SQL_PATH%" "%INSTALL_DIR%\database"
if %errorLevel% neq 0 (
    echo Failed to copy SQL file.
    pause
    exit /b 1
)

REM Copy CONFIG file
copy /Y "%CONFIG_PATH%" "%INSTALL_DIR%"
if %errorLevel% neq 0 (
    echo Failed to copy CONFIG file.
    pause
    exit /b 1
)

REM Copy LOG file
if not exist "%INSTALL_DIR%\resources" mkdir "%INSTALL_DIR%\resources"
if not exist "%INSTALL_DIR%\logs" mkdir "%INSTALL_DIR%\logs"
copy /Y "%LOGS_PATH%" "%INSTALL_DIR%\resources"
echo Application Installed > "%INSTALL_DIR%\logs\application.log"
if %errorLevel% neq 0 (
    echo Failed to copy SQL file.
    pause
    exit /b 1
)

pre-req-install.bat
pause

echo Installation completed successfully.
echo Please run the application using: java -jar "%INSTALL_DIR%\%JAR_NAME%"
java -jar "%INSTALL_DIR%\%JAR_NAME%"

pause
endlocal