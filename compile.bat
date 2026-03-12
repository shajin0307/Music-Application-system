@echo off
echo ================================
echo  Compiling Spotify Music System
echo ================================
echo.

if not exist build mkdir build

javac -d build -encoding UTF-8 src\main\java\com\spotify\model\*.java src\main\java\com\spotify\service\*.java src\main\java\com\spotify\ui\*.java src\main\java\com\spotify\App.java

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b 1
)

echo.
echo [SUCCESS] Compilation successful!
echo Run 'run.bat' to start the application.
echo.
