@echo off

:: Variables for file names
set JAVA_INSTALLER=JavaSetup8u431.exe
set MARIADB_INSTALLER=mariadb-11.5.2-winx64.msi
set SQL_FILE=createDbQuery.sql

:: Ensure required files exist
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

if not exist %SQL_FILE% (
    echo Error: SQL file '%SQL_FILE%' not found.
    pause
    exit /b 1
)

:: Step 1: Install Java
echo Installing Java...
start /wait %JAVA_INSTALLER%
if %errorlevel% neq 0 (
    echo Java installation failed.
    pause
    exit /b 1
)
echo Java installed successfully.

:: Step 2: Install MariaDB
echo Installing MariaDB...
msiexec /i %MARIADB_INSTALLER% /quiet /norestart
if %errorlevel% neq 0 (
    echo MariaDB installation failed.
    pause
    exit /b 1
)
echo MariaDB installed successfully.

REM Define the path to MariaDB's bin folder
set "MARIADB_PATH=C:\Program Files\MariaDB 11.5\bin"

REM Check if the path is already in the PATH environment variable
echo %PATH% | find /i "%MARIADB_PATH%" >nul
if not errorlevel 1 (
    echo MariaDB path is already in PATH.
)

REM Add MariaDB's bin folder to the PATH
echo Adding MariaDB to PATH...
setx PATH "%PATH%;%MARIADB_PATH%"

REM Inform the user
echo MariaDB path added successfully. Please restart your Command Prompt to apply changes.


:: Step 3: Start MariaDB service
echo Starting MariaDB service...
net start MariaDB
if %errorlevel% neq 0 (
    echo Failed to start MariaDB service. Ensure it is installed properly.
    pause
    exit /b 1
)

:: Step 4: Execute SQL file to create database
echo Executing SQL file to create database...
echo Please enter the MariaDB root password when prompted.
mysql -u root -p < %SQL_FILE%
if %errorlevel% neq 0 (
    echo Failed to execute SQL file.
    pause
    exit /b 1
)

echo Database setup completed successfully!
pause
