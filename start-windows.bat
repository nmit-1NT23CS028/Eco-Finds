@echo off
cd /d "%~dp0backend"
where java >nul 2>nul
if errorlevel 1 (
  echo Java 21 is required. Install a Java 21 JDK and reopen your terminal.
  pause
  exit /b 1
)
echo Eco Finds is starting at http://localhost:8080
java -cp "runtime/classes;runtime/lib/*" com.ecofinds.EcoFinds
pause
