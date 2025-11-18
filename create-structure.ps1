# Script para criar estrutura de diretórios da FASE 1

$basePath = "C:\Users\LENOVO\Documents\development\JavaFX\catequese\src\main\java\co\ao\sigp\catequese"

# Criar estrutura domain
New-Item -ItemType Directory -Force -Path "$basePath\domain\model\enums"
New-Item -ItemType Directory -Force -Path "$basePath\domain\repository"
New-Item -ItemType Directory -Force -Path "$basePath\domain\service"
New-Item -ItemType Directory -Force -Path "$basePath\domain\exception"

# Criar estrutura infrastructure
New-Item -ItemType Directory -Force -Path "$basePath\infrastructure\security"
New-Item -ItemType Directory -Force -Path "$basePath\infrastructure\javafx"

# Criar estrutura ui
New-Item -ItemType Directory -Force -Path "$basePath\ui\controller"
New-Item -ItemType Directory -Force -Path "$basePath\ui\component"

# Criar diretório para FXML
$resourcesPath = "C:\Users\LENOVO\Documents\development\JavaFX\catequese\src\main\resources"
New-Item -ItemType Directory -Force -Path "$resourcesPath\fxml"
New-Item -ItemType Directory -Force -Path "$resourcesPath\css"
New-Item -ItemType Directory -Force -Path "$resourcesPath\images"

Write-Host "Estrutura de diretórios criada com sucesso!" -ForegroundColor Green
