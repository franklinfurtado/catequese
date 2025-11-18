@echo off
echo ================================================
echo SIGP CATEQUESE - Executar Flyway Manualmente
echo ================================================
echo.

REM Configurar JAVA_HOME
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

REM Limpar variaveis problematicas
set JAVA_TOOL_OPTIONS=

echo Executando Flyway via Maven...
echo.

REM Executar Flyway clean e migrate
mvn flyway:info -Dflyway.url=jdbc:mysql://localhost:3306/sigp_catequese_new?createDatabaseIfNotExist=true -Dflyway.user=root -Dflyway.password=root

echo.
echo Executando migration...
mvn flyway:migrate -Dflyway.url=jdbc:mysql://localhost:3306/sigp_catequese_new?createDatabaseIfNotExist=true -Dflyway.user=root -Dflyway.password=root

echo.
echo ================================================
echo Flyway executado!
echo ================================================
pause
