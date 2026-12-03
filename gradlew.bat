@rem Gradle wrapper script for servicely-next
@if "%DEBUG%" == "" @echo off
@rem Set local scope for the variables with windows NT shell
if "%OS%"=="Windows_NT" setlocal

set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_HOME=%DIRNAME%..

if defined JAVA_HOME goto findJavaFromJavaHome

set JAVA_EXE=java.exe
%JAVA_EXE% -version >NUL 2>&1
if "%ERRORLEVEL%" == "0" goto init

echo.
echo ERROR: JAVA_HOME is not set correctly.
echo.
goto fail

:findJavaFromJavaHome
set JAVA_HOME=%JAVA_HOME:"=%
set JAVA_EXE=%JAVA_HOME%/bin/java.exe

if exist "%JAVA_EXE%" goto init

echo.
echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME%
echo.
goto fail

:init
set GRADLE_WRAPPER_JAR="%APP_HOME%\gradle\wrapper\gradle-wrapper.jar"

if not exist "%GRADLE_WRAPPER_JAR%" goto download

"%JAVA_EXE%" -Dorg.gradle.appname=gradle-wrapper -classpath "%GRADLE_WRAPPER_JAR%" org.gradle.wrapper.GradleWrapperMain %*
goto end

:download
echo Downloading Gradle wrapper...
powershell -Command "& { \$client = New-Object System.Net.WebClient; \$client.DownloadFile('https://services.gradle.org/distributions/gradle-8.10.2-bin.zip', '%TEMP%\gradle-wrapper.zip'); Expand-Archive -Path '%TEMP%\gradle-wrapper.zip' -DestinationPath '%APP_HOME%\gradle\wrapper' }"
goto init

:end
@endlocal
:fail
exit /b 1
