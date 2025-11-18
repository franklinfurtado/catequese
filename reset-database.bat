@echo off
echo ================================================
echo SIGP CATEQUESE - Reset Database
echo ================================================
echo.
echo AVISO: Este script vai APAGAR e RECRIAR o banco de dados!
echo Pressione Ctrl+C para cancelar ou
pause

echo.
echo Removendo banco de dados antigo...
mysql -u root -proot -e "DROP DATABASE IF EXISTS sigp_catequese_new;"

echo Criando novo banco de dados...
mysql -u root -proot -e "CREATE DATABASE sigp_catequese_new CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

echo.
echo Banco de dados resetado com sucesso!
echo.
echo Agora execute: mvn clean compile
echo.
pause
