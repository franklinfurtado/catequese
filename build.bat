@echo off
echo ================================================
echo SIGP CATEQUESE - Script de Compilacao
echo ================================================
echo.

REM Configurar JAVA_HOME
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

echo Java Home: %JAVA_HOME%
echo.

REM Verificar versao do Java
java -version
echo.

REM Limpar variaveis problematicas
set JAVA_TOOL_OPTIONS=

echo Compilando o projeto...
echo.

REM Compilar com Maven
mvn clean install -DskipTests

echo.
echo ================================================
echo Compilacao concluida!
echo ================================================
pause
