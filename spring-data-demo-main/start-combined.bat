@echo off
echo 🚀 Запуск объединенной системы Bookstore + AI...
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

REM Остановка существующих контейнеров
echo 🛑 Остановка существующих контейнеров...
docker-compose -f docker-compose-combined.yml down

echo.
echo 🚀 Запуск объединенных сервисов...
docker-compose -f docker-compose-combined.yml up --build -d

if %errorlevel% neq 0 (
    echo ❌ Ошибка запуска контейнеров
    pause
    exit /b 1
)

echo.
echo ✅ Все сервисы запущены успешно!
echo.
echo 🌐 Доступные сервисы:
echo    📚 Bookstore API: http://localhost:8080
echo    🤖 AI Service: http://localhost:8081
echo    🖥️  Web UI: http://localhost:3000
echo    🗄️  Database: localhost:5432
echo.
echo 📖 API Endpoints:
echo    Bookstore:
echo      GET  http://localhost:8080/api/v1/books
echo      GET  http://localhost:8080/api/v1/authors
echo    AI Service:
echo      GET  http://localhost:8081/api/health
echo.
echo 🛑 Для остановки выполните: docker-compose -f docker-compose-combined.yml down
echo.
pause
