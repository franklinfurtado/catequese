@echo off
echo ================================================
echo SIGP CATEQUESE - Verificacao de Banco de Dados
echo ================================================
echo.

echo Verificando conexao com MySQL...
echo.

REM Tenta conectar no MySQL e exibir bancos
mysql -u root -proot -e "SHOW DATABASES;" 2>nul

if errorlevel 1 (
    echo [ERRO] Nao foi possivel conectar ao MySQL!
    echo.
    echo Verifique:
    echo 1. MySQL esta rodando?
    echo 2. Usuario: root
    echo 3. Senha: root
    echo.
    pause
    exit /b 1
)

echo.
echo ================================================
echo Verificando banco sigp_catequese_new...
echo ================================================

mysql -u root -proot -e "USE sigp_catequese_new; SHOW TABLES;" 2>nul

if errorlevel 1 (
    echo.
    echo Banco sigp_catequese_new nao existe. Sera criado automaticamente na primeira execucao.
) else (
    echo.
    echo Tabelas existentes no banco:
    mysql -u root -proot -D sigp_catequese_new -e "SHOW TABLES;"
    
    echo.
    echo Verificando tabela flyway_schema_history:
    mysql -u root -proot -D sigp_catequese_new -e "SELECT version, description, type, installed_on FROM flyway_schema_history ORDER BY installed_rank;" 2>nul
)

echo.
echo ================================================
echo Verificacao concluida!
echo ================================================
pause
