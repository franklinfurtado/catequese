@echo off
echo ================================================
echo SIGP CATEQUESE - Execucao Direta
echo ================================================
echo.

REM Configurar JAVA_HOME
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

REM Limpar variaveis problematicas
set JAVA_TOOL_OPTIONS=

echo Verificando compilacao...
if not exist "target\catequese-1.0.0-SNAPSHOT.jar" (
    echo Projeto nao compilado. Execute build.bat primeiro!
    pause
    exit /b 1
)

echo Iniciando aplicacao via Spring Boot...
echo.

REM Executar via Spring Boot
java -jar target\catequese-1.0.0-SNAPSHOT.jar

pause
