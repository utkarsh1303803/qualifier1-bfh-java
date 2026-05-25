@echo off
echo ========================================
echo Running Bajaj Finserv Health Qualifier 1
echo ========================================
echo.

if not exist "target\qualifier-1-0.0.1.jar" (
    echo ERROR: JAR file not found!
    echo Please run build.cmd first
    exit /b 1
)

echo Starting application...
echo.
java -jar target\qualifier-1-0.0.1.jar

echo.
echo ========================================
echo Application finished
echo ========================================
