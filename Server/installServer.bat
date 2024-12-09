@echo off
REM Check for administrative privileges
net session >nul 2>&1
if %errorLevel% neq 0 (
    echo Please run this script with administrative privileges.
    pause
    exit /b 1
)
REM Set the working directory to the script's location 
cd /d "%~dp0"
REM Variables for file names
set JAVA_INSTALLER=Pre-Req\JavaSetup8u431.exe
set LAUNCH4J_INSTALLER=Pre-Req\launch4j-3.50.exe
set MARIADB_INSTALLER=Pre-Req\mariadb-11.5.2-winx64.msi
set SQL_FILE=createDbQuery.sql

REM Set the installation directory
set INSTALL_DIR=C:\Program Files\KalimaEditorServer
set JAR_NAME=KalimaEditorServer.jar

REM Set paths for the files
set JAR_PATH=Pre-Req\%JAR_NAME%
set SQL_PATH=resources\Database\"%SQL_FILE%"
set CONFIG_PATH=config.properties
set LOGS_PATH=resources\log4j2.xml
set LAUNCH4J_CONFIG_PATH=Launch4j.xml

set "JAVA_INSTALLED_PATH=C:\Program Files\Java\jre1.8.0_431\bin\java.exe"
set "LAUNCH4J_INSTALLED_PATH=C:\Program Files (x86)\Launch4j\launch4j.exe"
set "MARIADB_INSTALLED_PATH=C:\Program Files\MariaDB 11.5\bin\mariadb.exe"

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

REM Copy Log file
if not exist "%INSTALL_DIR%\resources" mkdir "%INSTALL_DIR%\resources"
if not exist "%INSTALL_DIR%\logs" mkdir "%INSTALL_DIR%\logs"
echo installed > "%INSTALL_DIR%\logs\application.log"
copy /Y "%LOGS_PATH%" "%INSTALL_DIR%\resources"
if %errorLevel% neq 0 (
    echo Failed to copy SQL file.
    pause
    exit /b 1
)

REM Copy Launch4j file
copy /Y "%LAUNCH4J_CONFIG_PATH%" "%INSTALL_DIR%"
if %errorLevel% neq 0 (
    echo Failed to copy CONFIG file.
    pause
    exit /b 1
)

REM Ensure required files exist
if not exist %JAVA_INSTALLER% (
    echo Error: Java installer '%JAVA_INSTALLER%' not found.
    pause
    exit /b 1
)

if not exist %MARIADB_INSTALLER% (
    echo Error: MariaDB installer '%MARIADB_INSTALLER%' not found.
    pause
    exit /b 1
)

if not exist %SQL_PATH% (
    echo Error: SQL file '%SQL_FILE%' not found.
    pause
    exit /b 1
)

if not exist %LAUNCH4J_INSTALLER% (
    echo Error: Launch4j installer '%LAUNCH4J_INSTALLER%' not found.
    pause
    exit /b 1
)

REM Step 1: Install Java
echo Installing Java...
if exist "%JAVA_INSTALLED_PATH%" (
    echo Java already installed
) else (
    start /wait %JAVA_INSTALLER%
    if %errorlevel% neq 0 (
        echo Java installation failed.
        pause
        exit /b 1
    )
    echo Java installed successfully
)

REM Define the path to Java's bin folder
set "JAVA_PATH=C:\Program Files\Java\jre1.8.0_431"

REM Check if the path is already in the PATH environment variable
echo %PATH% | find /i "%JAVA_PATH%\bin\java.exe" >nul
if errorlevel 1 (
    REM Add Java's bin folder to the PATH
    echo Adding Java to PATH...
    setx JAVA_HOME "%JAVA_PATH%" /M
    setx PATH "%PATH%;%JAVA_HOME%\bin" /M
    REM Inform the user
    echo Java path added successfully. Please restart your Command Prompt to apply changes.
) else (
    echo Java path is already in PATH.
)

REM Step 1.1: Install Launch4j
echo Installing Launch4j...
if not exist "%LAUNCH4J_INSTALLED_PATH%" (
    start /wait %LAUNCH4J_INSTALLER%
    if %errorlevel% neq 0 (
        echo Launch4j installation failed.
        pause
        exit /b 1
    )
    echo Launch4j installed successfully
) else (
    echo Launch4j already installed
)

REM Step 2: Install MariaDB
echo Installing MariaDB...
if not exist "%MARIADB_INSTALLED_PATH%" ( 
    start /wait %MARIADB_INSTALLER%
    if %errorlevel% neq 0 (
       echo MariaDB installation failed.
       pause
       exit /b 1
     )
     echo MariaDB installed successfully.
) else (
    echo MariaDB is already installed.
)

REM Define the path to MariaDB's bin folder
set "MARIADB_PATH=C:\Program Files\MariaDB 11.5\bin"

REM Check if the path is already in the PATH environment variable
echo %PATH% | find /i "%MARIADB_PATH%" >nul
if errorlevel 1 (
    REM Add MariaDB's bin folder to the PATH
    echo Adding MariaDB to PATH...
    setx PATH "%PATH%;%MARIADB_PATH%"
    REM Inform the user
    echo MariaDB path added successfully. Please restart your Command Prompt to apply changes.
) else (
    echo MariaDB path is already in PATH.
)

REM Step 3: Execute SQL file to create database
echo Executing SQL file to create database...
echo Please enter the MariaDB root password when prompted.
mysql -u root -p < %SQL_PATH%
if %errorlevel% neq 0 (
    echo Failed to execute SQL file.
    pause
)

echo Database setup completed successfully!
pause

echo Installation completed successfully.
echo Please run the application using: java -jar "%INSTALL_DIR%\%JAR_NAME%"

REM Path to Launch4j executable
set "LAUNCH4J_PATH=C:\Program Files (x86)\Launch4j\launch4j.exe"

REM Run Launch4j
echo Creating EXE from JAR...
"%LAUNCH4J_PATH%" "%INSTALL_DIR%\%LAUNCH4J_CONFIG_PATH%"

if %errorlevel% neq 0 (
    echo EXE creation failed.
    pause
    exit /b 1
)
echo EXE created successfully!

pause