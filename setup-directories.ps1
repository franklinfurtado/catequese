# Script PowerShell para criar estrutura de diretórios
Write-Host "Criando estrutura de diretórios..." -ForegroundColor Green

$directories = @(
    "src\main\java\co\ao\sigp\catequese\config",
    "src\main\java\co\ao\sigp\catequese\domain\model\enums",
    "src\main\java\co\ao\sigp\catequese\domain\repository",
    "src\main\java\co\ao\sigp\catequese\domain\service",
    "src\main\java\co\ao\sigp\catequese\domain\exception",
    "src\main\java\co\ao\sigp\catequese\infrastructure\security",
    "src\main\java\co\ao\sigp\catequese\infrastructure\javafx",
    "src\main\java\co\ao\sigp\catequese\ui\controller",
    "src\main\java\co\ao\sigp\catequese\ui\view",
    "src\main\java\co\ao\sigp\catequese\ui\component",
    "src\main\resources\db\migration",
    "src\main\resources\fxml",
    "src\main\resources\css",
    "src\main\resources\images",
    "src\test\java\co\ao\sigp\catequese",
    "src\test\resources"
)

foreach ($dir in $directories) {
    New-Item -ItemType Directory -Force -Path $dir | Out-Null
    Write-Host "Criado: $dir" -ForegroundColor Cyan
}

Write-Host "`nEstrutura criada com sucesso!" -ForegroundColor Green
