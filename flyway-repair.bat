@echo off
echo ================================================
echo SIGP CATEQUESE - Reparar Flyway
echo ================================================
echo.

echo ATENCAO: Este script vai limpar o historico do Flyway
echo e reexecutar todas as migrations do zero.
echo.
echo Isso NAO apagara seus dados, apenas o historico de versoes.
echo.
pause

echo.
echo Conectando ao MySQL...

REM Reparar Flyway (limpa checksums incorretos)
mysql -u root -proot sigp_catequese_new -e "DELETE FROM flyway_schema_history WHERE version = '001';"

if errorlevel 1 (
    echo.
    echo [ERRO] Nao foi possivel conectar ao MySQL!
    echo Verifique se o MySQL esta rodando.
    pause
    exit /b 1
)

echo.
echo Historico da versao 001 removido!
echo.
echo Agora execute novamente: run-direct.bat
echo.
pause
