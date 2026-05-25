@echo off
echo ========================================
echo Building Bajaj Finserv Health Qualifier 1
echo ========================================
echo.

REM Set Maven path (update if needed)
set MAVEN_CMD=C:\Users\singh\Downloads\apache-maven-3.9.16-bin\apache-maven-3.9.16\bin\mvn.cmd

REM Clean and build
echo Running: mvn clean package -DskipTests
%MAVEN_CMD% clean package -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo BUILD SUCCESS!
    echo ========================================
    echo JAR Location: target\qualifier-1-0.0.1.jar
    echo.
    echo To run the application:
    echo java -jar target\qualifier-1-0.0.1.jar
    echo.
) else (
    echo.
    echo ========================================
    echo BUILD FAILED!
    echo ========================================
    exit /b 1
)
