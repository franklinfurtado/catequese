@echo off
echo ================================================
echo SIGP CATEQUESE - Reset de Senha do Usuario Root
echo ================================================
echo.

mysql -u root -proot sigp_catequese_new -e "UPDATE seguranca_utilizador SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', tentativas_login = 0, status = 'ATIVO' WHERE username = 'root';"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ================================================
    echo Senha resetada com sucesso!
    echo Usuario: root
    echo Senha: admin123
    echo ================================================
) else (
    echo.
    echo ERRO ao resetar senha!
)

echo.
pause
