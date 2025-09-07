@echo off
echo 🐳 Запуск Bookstore Application в Docker...
echo.

REM Проверка наличия Docker
docker --version >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ Docker не найден
    echo 💡 Установите Docker Desktop с https://docker.com
    pause
    exit /b 1
)

echo ✅ Docker найден
echo.

REM Проверка наличия docker-compose
docker-compose --version >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ Docker Compose не найден
    echo 💡 Установите Docker Compose
    pause
    exit /b 1
)

echo ✅ Docker Compose найден
echo.

echo 🚀 Запуск контейнеров...
docker-compose up -d

if %errorlevel% neq 0 (
    echo ❌ Ошибка запуска контейнеров
    pause
    exit /b 1
)

echo.
echo ✅ Контейнеры запущены успешно!
echo.
echo 🌐 Доступные сервисы:
echo    📚 API: http://localhost:8080
echo    🖥️  Web UI: http://localhost:3000
echo    🗄️  Database: localhost:5432
echo.
echo 📖 API Endpoints:
echo    GET  http://localhost:8080/api/v1/books
echo    GET  http://localhost:8080/api/v1/authors
echo.
echo 🛑 Для остановки выполните: docker-compose down
echo.
pause
