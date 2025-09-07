@echo off
echo 🚀 Запуск Bookstore Application...
echo.

REM Проверка наличия Maven
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo ❌ Maven не найден в PATH
    echo 💡 Используйте IDE для запуска проекта
    echo 📖 См. README_RUN.md для инструкций
    pause
    exit /b 1
)

echo ✅ Maven найден, компилируем проект...
mvn clean compile

if %errorlevel% neq 0 (
    echo ❌ Ошибка компиляции
    pause
    exit /b 1
)

echo ✅ Компиляция успешна, запускаем приложение...
mvn spring-boot:run
