@echo off
rem MT_SW: uruchamia zbudowana aplikacje webowa na Windowsie (tylko ten komputer). GPL-3.0-or-later.
chcp 65001 >nul
cd /d "%~dp0..\.."

if not exist "build\web\index.html" (
    echo Brak zbudowanej aplikacji w folderze build\web.
    goto koniec
)

set "PYTHON="
py -3 -c "import sys; sys.exit(sys.version_info < (3, 10))" >nul 2>&1 && set "PYTHON=py -3"
if not defined PYTHON python -c "import sys; sys.exit(sys.version_info < (3, 10))" >nul 2>&1 && set "PYTHON=python"
if not defined PYTHON (
    echo Potrzebny Python 3.10 lub nowszy: https://www.python.org/downloads/
    goto koniec
)

echo Aplikacja: http://localhost:8765
echo Zatrzymanie: zamknij to okno.
start "" /b cmd /c "timeout /t 2 /nobreak >nul & start http://localhost:8765"
%PYTHON% server\web\server.py --site build\web --logs build\web-logs --port 8765 --radio-relay

:koniec
pause
