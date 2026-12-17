@echo off
cd /d "%~dp0"
if not exist ".git" (
    git init
)
git add .
git commit -m "Configuración inicial de MotorSur con .gitignore y README"
git branch -M main
echo.
echo Listo. Ahora vincula tu repositorio remoto y haz push:
echo   git remote add origin https://github.com/TU_USUARIO/TU_REPO.git
echo   git push -u origin main
pause
