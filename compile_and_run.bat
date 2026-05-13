@echo off
REM ============================================================
REM GameVerse Hub - Compilation and Run Script for Windows
REM ============================================================
REM 
REM This script automates the compilation and execution
REM of the GameVerse Hub application on Windows.
REM
REM Usage: compile_and_run.bat
REM
REM Features:
REM - Automatic compilation
REM - Error checking
REM - Progress feedback
REM - Runs application on success
REM ============================================================

setlocal enabledelayedexpansion

REM Color codes (Windows 10+)
color 0B

REM Get project directory
for %%I in ("%~dp0.") do set "PROJECT_DIR=%%~fI"
set "SOURCE_DIR=%PROJECT_DIR%\src"
set "BUILD_DIR=%PROJECT_DIR%\bin"
set "MAIN_CLASS=com.gamereverse.hub.Main"

REM Title
cls
echo.
echo ============================================================
echo  GameVerse Hub - Windows Build and Run Script
echo ============================================================
echo.

REM Check if Java is installed
echo Checking Java installation...
java -version >nul 2>&1
if errorlevel 1 (
    color 0C
    echo Error: Java is not installed or not in PATH.
    echo Please install Java 8 or higher from:
    echo https://www.oracle.com/java/technologies/javase-downloads.html
    pause
    exit /b 1
)

echo [OK] Java found
echo.

REM Check source directory
if not exist "%SOURCE_DIR%" (
    color 0C
    echo Error: Source directory not found: %SOURCE_DIR%
    pause
    exit /b 1
)

echo [OK] Source directory found
echo.

REM Create build directory
if not exist "%BUILD_DIR%" (
    echo Creating build directory...
    mkdir "%BUILD_DIR%"
    echo [OK] Build directory created
) else (
    echo [OK] Build directory exists
)

echo.
echo ============================================================
echo  Compiling Project
echo ============================================================
echo.
echo This may take a few moments...
echo.

REM Compile all Java files
echo Compiling...
javac -d "%BUILD_DIR%" ^
    "%SOURCE_DIR%\com\gamereverse\hub\Main.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\utils\ColorUtils.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\utils\FontUtils.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\utils\AnimationUtils.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\models\User.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\models\GameScore.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\models\GameResult.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\services\AuthenticationService.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\services\ScoreboardService.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\services\GameSessionService.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\GradientPanel.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\AnimatedButton.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\GlassPanel.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\ParticleEffect.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\AnimatedCard.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\AnimatedTextField.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\games\Game.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\games\TicTacToe.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\games\QuizGame.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\games\NumberGuessingGame.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\LoginPanel.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\SplashScreen.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\DashboardPanel.java" ^
    "%SOURCE_DIR%\com\gamereverse\hub\ui\MainWindow.java"

if errorlevel 1 (
    color 0C
    echo.
    echo ============================================================
    echo  Compilation Failed!
    echo ============================================================
    echo.
    echo Check the error messages above.
    pause
    exit /b 1
) else (
    color 0B
    echo [OK] Compilation successful!
    echo.
)

REM Verify main class exists
if not exist "%BUILD_DIR%\com\gamereverse\hub\Main.class" (
    color 0C
    echo Error: Main class not found after compilation
    pause
    exit /b 1
)

echo ============================================================
echo  Build Verification
echo ============================================================
echo.
echo [OK] Main class verified
echo [OK] Build complete and ready to launch
echo.

REM Ask user
set /p launch="Launch GameVerse Hub now? (y/n): "
if /i "%launch%"=="y" (
    echo.
    echo ============================================================
    echo  Starting GameVerse Hub
    echo ============================================================
    echo.
    
    REM Run application
    java -cp "%BUILD_DIR%" %MAIN_CLASS%
    
    echo.
    echo ============================================================
    echo  Application Closed
    echo ============================================================
    echo.
) else (
    echo.
    echo To run manually, execute:
    echo   java -cp "%BUILD_DIR%" %MAIN_CLASS%
    echo.
)

pause
endlocal
