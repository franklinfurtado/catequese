@echo off
echo Criando estrutura de diretorios para validadores...

if not exist "C:\Users\LENOVO\Documents\development\JavaFX\catequese\src\main\java\co\ao\sigp\catequese\domain\validator" (
    mkdir "C:\Users\LENOVO\Documents\development\JavaFX\catequese\src\main\java\co\ao\sigp\catequese\domain\validator"
    echo Diretorio validator criado.
) else (
    echo Diretorio validator ja existe.
)

if not exist "C:\Users\LENOVO\Documents\development\JavaFX\catequese\documentos_desenvolvimento\fase2\validators" (
    mkdir "C:\Users\LENOVO\Documents\development\JavaFX\catequese\documentos_desenvolvimento\fase2\validators"
    echo Diretorio documentos validators criado.
) else (
    echo Diretorio documentos validators ja existe.
)

echo.
echo Estrutura criada com sucesso!
pause
