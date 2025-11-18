@echo off
chcp 65001 > nul
echo ================================================
echo SIGP CATEQUESE - FASE 2: VERIFICAÇÃO
echo ================================================
echo.

echo Verificando estrutura do projeto...
echo.

REM Verifica Repositories
echo [1/5] Verificando Repositories...
if exist "src\main\java\co\ao\sigp\catequese\domain\repository\CatecumenoRepository.java" (
    echo ✓ CatecumenoRepository.java
) else (
    echo ✗ CatecumenoRepository.java - FALTANDO
)

if exist "src\main\java\co\ao\sigp\catequese\domain\repository\CatequistaRepository.java" (
    echo ✓ CatequistaRepository.java
) else (
    echo ✗ CatequistaRepository.java - FALTANDO
)

if exist "src\main\java\co\ao\sigp\catequese\domain\repository\TurmaRepository.java" (
    echo ✓ TurmaRepository.java
) else (
    echo ✗ TurmaRepository.java - FALTANDO
)

if exist "src\main\java\co\ao\sigp\catequese\domain\repository\PresencaRepository.java" (
    echo ✓ PresencaRepository.java
) else (
    echo ✗ PresencaRepository.java - FALTANDO
)

echo.

REM Verifica Services
echo [2/5] Verificando Services...
if exist "src\main\java\co\ao\sigp\catequese\domain\service\CatecumenoService.java" (
    echo ✓ CatecumenoService.java
) else (
    echo ✗ CatecumenoService.java - FALTANDO
)

echo.

REM Verifica Exceptions
echo [3/5] Verificando Exceptions...
if exist "src\main\java\co\ao\sigp\catequese\domain\exception\BusinessException.java" (
    echo ✓ BusinessException.java
) else (
    echo ✗ BusinessException.java - FALTANDO
)

if exist "src\main\java\co\ao\sigp\catequese\domain\exception\EntityNotFoundException.java" (
    echo ✓ EntityNotFoundException.java
) else (
    echo ✗ EntityNotFoundException.java - FALTANDO
)

if exist "src\main\java\co\ao\sigp\catequese\domain\exception\DuplicateEntityException.java" (
    echo ✓ DuplicateEntityException.java
) else (
    echo ✗ DuplicateEntityException.java - FALTANDO
)

if exist "src\main\java\co\ao\sigp\catequese\domain\exception\ValidationException.java" (
    echo ✓ ValidationException.java
) else (
    echo ✗ ValidationException.java - FALTANDO
)

echo.

REM Verifica Documentação
echo [4/5] Verificando Documentação...
if exist "FASE2_CHECKLIST.md" (
    echo ✓ FASE2_CHECKLIST.md
) else (
    echo ✗ FASE2_CHECKLIST.md - FALTANDO
)

if exist "FASE2_GUIA_RAPIDO.md" (
    echo ✓ FASE2_GUIA_RAPIDO.md
) else (
    echo ✗ FASE2_GUIA_RAPIDO.md - FALTANDO
)

echo.

REM Compilação
echo [5/5] Testando compilação...
echo.
mvn clean compile -q

if %ERRORLEVEL% EQU 0 (
    echo ✓ Compilação bem-sucedida
) else (
    echo ✗ Erro na compilação
    echo.
    echo Execute: mvn clean compile
    echo Para ver os erros detalhados
)

echo.
echo ================================================
echo RESUMO FASE 2
echo ================================================
echo.
echo ARQUIVOS TEMPLATES CRIADOS:
echo   - 4 Repositories (Catecumeno, Catequista, Turma, Presenca)
echo   - 1 Service completo (CatecumenoService)
echo   - 4 Exceptions customizadas
echo   - 2 Documentos de guia
echo.
echo PRÓXIMOS PASSOS:
echo   1. Criar repositories restantes
echo   2. Criar services restantes  
echo   3. Implementar validators
echo   4. Criar DTOs e Mappers
echo   5. Escrever testes
echo.
echo Consulte FASE2_GUIA_RAPIDO.md para instruções
echo.
pause
