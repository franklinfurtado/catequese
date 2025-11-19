@echo off
echo ================================================
echo SIGP CATEQUESE - TESTE DE COMPILACAO FASE 2
echo ================================================
echo.

cd /d "%~dp0..\..\..\"

echo [1/2] Limpando projeto...
call mvn clean -q

echo [2/2] Compilando projeto...
call mvn compile

echo.
echo ================================================
if %ERRORLEVEL% EQU 0 (
    echo COMPILACAO BEM-SUCEDIDA! ✓
) else (
    echo COMPILACAO FALHOU! ✗
)
echo ================================================

pause
