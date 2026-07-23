@echo off
setlocal

set "APP_HOME=%~dp0"

if not exist "%APP_HOME%gradle\wrapper\gradle-wrapper.jar" (
    echo Missing gradle\wrapper\gradle-wrapper.jar.
    echo Run SETUP_WINDOWS.bat first.
    exit /b 1
)

if defined JAVA_HOME (
    set "JAVA_EXE=%JAVA_HOME%\bin\java.exe"
) else (
    set "JAVA_EXE=java.exe"
)

"%JAVA_EXE%" -Xmx64m -Xms64m -Dorg.gradle.appname=gradlew -classpath "%APP_HOME%gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*
set "EXIT_CODE=%ERRORLEVEL%"

endlocal & exit /b %EXIT_CODE%
