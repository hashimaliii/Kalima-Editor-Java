@echo off
setlocal enabledelayedexpansion

REM Variables
set JAVA_VERSION=1.8.0
set DB_NAME=kalimaeditor
set SQL_SCRIPT=createDbQuery.sql
set INSTALL_DIR=C:\Program Files\MariaDB 10.6

REM Check if Java is installed
:check_java
java -version 2>nul | find "version" | find "%JAVA_VERSION%" >nul
if %errorlevel% equ 0 (
    echo Java %JAVA_VERSION% is already installed.
    goto check_mariadb
) else (
    echo Java %JAVA_VERSION% is not installed. Installing...
    powershell -Command "Start-Process msiexec.exe -ArgumentList '/i https://javadl.oracle.com/webapps/download/AutoDL?BundleId=244558_89d678f2be164786b292527658ca1605 /quiet /norestart' -Verb RunAs" || (
        echo Failed to install Java.
        echo Press Enter to exit...
        pause
        exit /b
    )
    echo Java installation complete.
)

REM Check if MariaDB is installed
:check_mariadb
where mysql >nul 2>&1
if %errorlevel% equ 0 (
    echo MariaDB is already installed.
    goto check_database
) else (
    echo MariaDB is not installed. Installing...
    powershell -Command "Start-Process msiexec.exe -ArgumentList '/i https://downloads.mariadb.com/MariaDB/mariadb-10.6.5-winx64.msi /quiet /norestart' -Verb RunAs" || (
        echo Failed to install MariaDB.
        echo Press Enter to exit...
        pause
        exit /b
    )
    echo MariaDB installation complete.
)

REM Check if the database exists
:check_database
echo Checking if database "%DB_NAME%" exists...
mysql -u root -e "SHOW DATABASES LIKE '%DB_NAME%';" >nul 2>&1
if %errorlevel% equ 0 (
    echo Database "%DB_NAME%" already exists.
    goto end
) else (
    echo Database "%DB_NAME%" does not exist. Creating database...
    if not exist "%SQL_SCRIPT%" (
        echo SQL script "%SQL_SCRIPT%" not found.
        echo Press Enter to exit...
        pause
        exit /b
    )
    mysql -u root < "%SQL_SCRIPT%" || (
        echo Failed to create database using "%SQL_SCRIPT%".
        echo Press Enter to exit...
        pause
        exit /b
    )
    echo Database "%DB_NAME%" created successfully.
)

:end
echo Setup completed successfully.
echo Press Enter to exit...
pause
exit /b 0
