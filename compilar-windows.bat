@echo off
setlocal
cd /d "%~dp0"
echo ==========================================
echo   AGROPESCA JACARE - VERIFICAR E COMPILAR
echo ==========================================
where java >nul 2>nul
if errorlevel 1 (
  echo [ERRO] Java nao encontrado. Instale um JDK 25 e configure JAVA_HOME/PATH.
  pause
  exit /b 1
)
for /f "tokens=3" %%v in ('java -version 2^>^&1 ^| findstr /i "version"') do set JAVA_VERSION=%%~v
for /f "tokens=1 delims=." %%m in ("%JAVA_VERSION%") do set JAVA_MAJOR=%%m
if not defined JAVA_MAJOR (
  echo [ERRO] Nao foi possivel identificar a versao do Java.
  pause
  exit /b 1
)
if %JAVA_MAJOR% LSS 25 (
  echo [ERRO] Encontrado Java %JAVA_MAJOR%. Este projeto requer Java 25.
  echo Instale JDK 25 e abra um novo terminal.
  pause
  exit /b 1
)
where python >nul 2>nul
if errorlevel 1 (
  echo [ERRO] Python 3 nao encontrado no PATH. Instale Python 3 para executar o verificador.
  pause
  exit /b 1
)
set GRADLE_CMD=
gradlew.bat --version >nul 2>nul
if not errorlevel 1 set GRADLE_CMD=gradlew.bat
if not defined GRADLE_CMD (
  where gradle >nul 2>nul
  if not errorlevel 1 set GRADLE_CMD=gradle
)
if not defined GRADLE_CMD (
  echo [ERRO] Gradle nao encontrado.
  echo Use o workflow do GitHub Actions incluido no projeto ou instale Gradle 9.9.0.
  pause
  exit /b 1
)
python verificar_projeto.py
if errorlevel 1 (
  echo [ERRO] A verificacao dos recursos falhou. Corrija os itens acima.
  pause
  exit /b 1
)
echo.
echo Iniciando Gradle build...
%GRADLE_CMD% --no-daemon clean build
if errorlevel 1 (
  echo [ERRO] A compilacao falhou. Envie o texto completo deste terminal para analise.
  pause
  exit /b 1
)
echo.
echo [OK] Compilacao concluida. JAR instalavel:
dir /b build\libs\agropesca-jacare-*.jar ^| findstr /v /c:"-sources.jar"
pause
