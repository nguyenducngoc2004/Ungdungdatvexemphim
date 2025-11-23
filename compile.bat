@echo off
echo Compiling Movie Ticket Booking Application...

if not exist "bin" mkdir bin
if not exist "bin\client" mkdir bin\client
if not exist "bin\server" mkdir bin\server
if not exist "bin\shared" mkdir bin\shared
if not exist "data" mkdir data

echo Compiling source files...
javac -cp ".;lib/*" -d bin src\shared\Request.java
javac -cp ".;lib/*;bin" -d bin src\server\*.java
javac -cp ".;lib/*;bin" -d bin src\client\*.java

if %errorlevel% == 0 (
    echo.
    echo ✅ Compilation successful!
    echo.
    echo 🎨 Design Features:
    echo    • Modern gradient backgrounds
    echo    • Smooth animations and hover effects
    echo    • Custom rounded buttons
    echo    • Professional color scheme
    echo    • Emoji icons support
    echo.
    echo 🚀 To run the application:
    echo    1. Start server: run-server.bat
    echo    2. Start client: run-client.bat
) else (
    echo ❌ Compilation failed!
    pause
)