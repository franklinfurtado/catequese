@echo off
echo ================================================
echo SIGP CATEQUESE - ORGANIZAR DOCUMENTACAO FASE 2
echo ================================================
echo.

cd /d "%~dp0..\..\..\"

echo [1/3] Criando estrutura de documentos...
if not exist "documentos_desenvolvimento\fase2" mkdir "documentos_desenvolvimento\fase2"
if not exist "documentos_desenvolvimento\fase2\md" mkdir "documentos_desenvolvimento\fase2\md"
if not exist "documentos_desenvolvimento\fase2\bat" mkdir "documentos_desenvolvimento\fase2\bat"

echo.
echo [2/3] Movendo documentos Markdown...
if exist "FASE2_CHECKLIST.md" copy "FASE2_CHECKLIST.md" "documentos_desenvolvimento\fase2\md\" >nul
if exist "FASE2_GUIA_RAPIDO.md" copy "FASE2_GUIA_RAPIDO.md" "documentos_desenvolvimento\fase2\md\" >nul
if exist "FASE2_RELATORIO_FINAL.md" copy "FASE2_RELATORIO_FINAL.md" "documentos_desenvolvimento\fase2\md\" >nul
if exist "FASE2_REPOSITORIES_COMPLETO.md" copy "FASE2_REPOSITORIES_COMPLETO.md" "documentos_desenvolvimento\fase2\md\" >nul
if exist "FASE2_SERVICES_COMPLETO.md" copy "FASE2_SERVICES_COMPLETO.md" "documentos_desenvolvimento\fase2\md\" >nul
if exist "FASE2_DTOS_MAPPERS.md" copy "FASE2_DTOS_MAPPERS.md" "documentos_desenvolvimento\fase2\md\" >nul

echo.
echo [3/3] Verificando estrutura final...
echo.
echo Estrutura criada:
tree /F documentos_desenvolvimento\fase2

echo.
echo ================================================
echo ✓ DOCUMENTACAO ORGANIZADA COM SUCESSO!
echo ================================================
echo.
echo Documentos disponiveis em:
echo - documentos_desenvolvimento\fase2\md\
echo - documentos_desenvolvimento\fase2\bat\
echo.

pause
