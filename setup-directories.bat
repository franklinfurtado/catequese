@echo off
echo Creating directory structure for SIGP-Catequese...

REM Main source directories
mkdir "src\main\java\co\ao\sigp\catequese\config" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\domain\model" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\domain\repository" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\domain\service" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\domain\exception" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\infrastructure\security" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\infrastructure\repository" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\backup" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\core" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\ui\controller" 2>nul
mkdir "src\main\java\co\ao\sigp\catequese\ui\util" 2>nul

REM Resources
mkdir "src\main\resources\db\migration" 2>nul
mkdir "src\main\resources\fxml" 2>nul
mkdir "src\main\resources\css" 2>nul
mkdir "src\main\resources\images" 2>nul

REM Test directories
mkdir "src\test\java\co\ao\sigp\catequese" 2>nul
mkdir "src\test\resources" 2>nul

echo Directory structure created successfully!
echo.
echo Next steps:
echo 1. Run: mvn clean install
echo 2. Configure MySQL database
echo 3. Run: mvn javafx:run
pause
