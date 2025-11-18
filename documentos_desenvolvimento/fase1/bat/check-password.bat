@echo off
echo ================================================
echo SIGP CATEQUESE - Verificar Senha no Banco
echo ================================================
echo.

mysql -u root -proot sigp_catequese_new -e "SELECT id, username, password, status, tentativas_login FROM seguranca_utilizador WHERE username = 'root';"

echo.
echo ================================================
echo Hash BCrypt esperado para 'admin123':
echo $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
echo ================================================
echo.
pause
