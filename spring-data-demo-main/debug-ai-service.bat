@echo off
echo 🔍 Диагностика проблем с AI сервисом...
echo.

REM Проверка статуса контейнеров
echo 📊 Статус контейнеров:
docker-compose -f docker-compose-combined.yml ps
echo.

REM Проверка логов AI сервиса
echo 📝 Логи AI сервиса (последние 50 строк):
docker-compose -f docker-compose-combined.yml logs --tail=50 ai-service
echo.

REM Проверка использования ресурсов
echo 💾 Использование ресурсов:
docker stats --no-stream --format "table {{.Container}}\t{{.CPUPerc}}\t{{.MemUsage}}\t{{.NetIO}}"
echo.

REM Проверка сетевых соединений
echo 🌐 Сетевые соединения AI сервиса:
docker exec ai-service netstat -tulpn 2>nul || echo "Контейнер не запущен или недоступен"
echo.

REM Проверка процессов в контейнере
echo 🔧 Процессы в AI контейнере:
docker exec ai-service ps aux 2>nul || echo "Контейнер не запущен или недоступен"
echo.

REM Проверка доступности сервиса
echo 🌐 Проверка доступности AI сервиса:
curl -f http://localhost:8081/api/health 2>nul && echo "✅ AI сервис доступен" || echo "❌ AI сервис недоступен"
echo.

echo 🛠️ Возможные решения:
echo 1. Проверьте, что путь C:/Practic_AI_Java существует и содержит Dockerfile
echo 2. Убедитесь, что AI сервис не зависит от PostgreSQL, если использует H2
echo 3. Проверьте, что endpoint /api/health существует в AI сервисе
echo 4. Увеличьте start_period в healthcheck до 60-120 секунд
echo 5. Используйте wget вместо curl в healthcheck
echo.

pause

