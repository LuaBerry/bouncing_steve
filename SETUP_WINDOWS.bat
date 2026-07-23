@echo off
setlocal EnableExtensions
cd /d "%~dp0"

echo ============================================================
echo Bouncing Steve 1.21.1 - first setup and build
echo ============================================================
echo.

where java >nul 2>nul
if errorlevel 1 (
    echo [ERROR] Java was not found.
    echo Install a 64-bit JDK 21, reopen this window, and run this file again.
    pause
    exit /b 1
)

echo [1/4] Java detected:
java -version
if errorlevel 1 (
    echo [ERROR] Java could not start.
    pause
    exit /b 1
)

echo.
set "WRAPPER_DIR=%CD%\gradle\wrapper"
set "WRAPPER_JAR=%WRAPPER_DIR%\gradle-wrapper.jar"
set "WRAPPER_URL=https://raw.githubusercontent.com/gradle/gradle/v9.5.1/gradle/wrapper/gradle-wrapper.jar"
set "EXPECTED_SHA256=497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7"

if not exist "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"

if not exist "%WRAPPER_JAR%" (
    echo [2/4] Downloading the official Gradle wrapper JAR...
    powershell -NoProfile -Command "$ErrorActionPreference='Stop'; Invoke-WebRequest -UseBasicParsing -Uri '%WRAPPER_URL%' -OutFile '%WRAPPER_JAR%'"
    if errorlevel 1 (
        echo [ERROR] Failed to download the Gradle wrapper.
        echo Check the internet connection and try again.
        pause
        exit /b 1
    )
) else (
    echo [2/4] Gradle wrapper JAR already exists.
)

for /f "usebackq delims=" %%H in (`powershell -NoProfile -Command "(Get-FileHash -Algorithm SHA256 -LiteralPath '%WRAPPER_JAR%').Hash.ToLowerInvariant()"`) do set "ACTUAL_SHA256=%%H"

if /I not "%ACTUAL_SHA256%"=="%EXPECTED_SHA256%" (
    echo [ERROR] Gradle wrapper checksum did not match.
    echo Expected: %EXPECTED_SHA256%
    echo Actual:   %ACTUAL_SHA256%
    del /q "%WRAPPER_JAR%" >nul 2>nul
    pause
    exit /b 1
)

echo [3/4] Gradle wrapper checksum verified.
echo.
echo [4/4] Downloading dependencies and building the mod...
call gradlew.bat clean build
if errorlevel 1 (
    echo.
    echo [ERROR] The build failed. Read the first ERROR section above.
    pause
    exit /b 1
)

echo.
echo ============================================================
echo BUILD SUCCESSFUL
echo Mod JAR: build\libs\bouncing-steve-1.0.0.jar
echo Do NOT install the file ending in -sources.jar.
echo ============================================================
pause
endlocal
