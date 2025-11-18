@echo off
echo ========================================
echo ORGANIZAR DOCUMENTACAO - FASE 2
echo ========================================
echo.

REM Criar estrutura de pastas
echo Criando estrutura de pastas...
if not exist "documentos_desenvolvimento" mkdir "documentos_desenvolvimento"
if not exist "documentos_desenvolvimento\fase1" mkdir "documentos_desenvolvimento\fase1"
if not exist "documentos_desenvolvimento\fase1\md" mkdir "documentos_desenvolvimento\fase1\md"
if not exist "documentos_desenvolvimento\fase1\bat" mkdir "documentos_desenvolvimento\fase1\bat"
if not exist "documentos_desenvolvimento\fase2" mkdir "documentos_desenvolvimento\fase2"
if not exist "documentos_desenvolvimento\fase2\md" mkdir "documentos_desenvolvimento\fase2\md"
if not exist "documentos_desenvolvimento\fase2\bat" mkdir "documentos_desenvolvimento\fase2\bat"

echo.
echo Movendo documentos da FASE 1...

REM Mover documentos MD da Fase 1
if exist "FASE1_*.md" move "FASE1_*.md" "documentos_desenvolvimento\fase1\md\" >nul 2>&1
if exist "CHECKLIST_FASE1.md" move "CHECKLIST_FASE1.md" "documentos_desenvolvimento\fase1\md\" >nul 2>&1
if exist "COMO_FINALIZAR_FASE1.md" move "COMO_FINALIZAR_FASE1.md" "documentos_desenvolvimento\fase1\md\" >nul 2>&1
if exist "GUIA_COMPLETAR_FASE1.md" move "GUIA_COMPLETAR_FASE1.md" "documentos_desenvolvimento\fase1\md\" >nul 2>&1
if exist "GUIA_RAPIDO_FASE1.md" move "GUIA_RAPIDO_FASE1.md" "documentos_desenvolvimento\fase1\md\" >nul 2>&1
if exist "CORRECOES_V002.md" move "CORRECOES_V002.md" "documentos_desenvolvimento\fase1\md\" >nul 2>&1
if exist "SENHA_FIX.md" move "SENHA_FIX.md" "documentos_desenvolvimento\fase1\md\" >nul 2>&1

REM Mover BATs da Fase 1
if exist "check-password.bat" move "check-password.bat" "documentos_desenvolvimento\fase1\bat\" >nul 2>&1
if exist "reset-password.bat" move "reset-password.bat" "documentos_desenvolvimento\fase1\bat\" >nul 2>&1

echo.
echo Movendo documentos da FASE 2...

REM Mover documentos MD da Fase 2
if exist "FASE2_*.md" move "FASE2_*.md" "documentos_desenvolvimento\fase2\md\" >nul 2>&1
if exist "START_FASE2.md" move "START_FASE2.md" "documentos_desenvolvimento\fase2\md\" >nul 2>&1

REM Mover BATs da Fase 2
if exist "verificar-fase2.bat" move "verificar-fase2.bat" "documentos_desenvolvimento\fase2\bat\" >nul 2>&1
if exist "criar-estrutura-validators.bat" move "criar-estrutura-validators.bat" "documentos_desenvolvimento\fase2\bat\" >nul 2>&1

echo.
echo ========================================
echo Documentacao organizada com sucesso!
echo ========================================
echo.
echo Estrutura criada:
echo   documentos_desenvolvimento\
echo     ├── fase1\
echo     │   ├── md\    (Documentos Markdown Fase 1)
echo     │   └── bat\   (Scripts Batch Fase 1)
echo     └── fase2\
echo         ├── md\    (Documentos Markdown Fase 2)
echo         └── bat\   (Scripts Batch Fase 2)
echo.
pause
