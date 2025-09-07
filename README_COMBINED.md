# 🚀 Объединенная система: Bookstore + AI Service

## 🎯 Описание

Объединенная система, состоящая из двух Spring Boot сервисов:
- **📚 Bookstore Service** (порт 8080) - управление книгами и авторами
- **🤖 AI Service** (порт 8081) - предсказание успеваемости студентов
- **🗄️ PostgreSQL** (порт 5432) - общая база данных
- **🖥️ Web UI** (порт 3000) - веб-интерфейс для тестирования

## 🚀 Быстрый запуск

### 1. Запуск через скрипт (Windows)
```bash
.\start-combined.bat
```

### 2. Запуск через Docker Compose
```bash
docker-compose -f docker-compose-combined.yml up --build -d
```

## 🌐 Доступные сервисы

После запуска будут доступны:

| Сервис | URL | Описание |
|--------|-----|----------|
| 📚 Bookstore API | http://localhost:8080 | REST API для управления книгами |
| 🤖 AI Service | http://localhost:8081 | AI сервис для предсказаний |
| 🖥️ Web UI | http://localhost:3000 | Веб-интерфейс для тестирования |
| 🗄️ Database | localhost:5432 | PostgreSQL база данных |

## 📖 API Endpoints

### Bookstore Service (Port 8080)

#### Книги
```bash
# Получить все книги
GET http://localhost:8080/api/v1/books

# Получить книгу по ID
GET http://localhost:8080/api/v1/books/{id}

# Создать книгу
POST http://localhost:8080/api/v1/books
Content-Type: application/json
{
  "title": "Название книги",
  "author": {"id": 1}
}

# Обновить книгу
PUT http://localhost:8080/api/v1/books/{id}

# Удалить книгу
DELETE http://localhost:8080/api/v1/books/{id}
```

#### Авторы
```bash
# Получить всех авторов
GET http://localhost:8080/api/v1/authors

# Получить автора по ID
GET http://localhost:8080/api/v1/authors/{id}

# Создать автора
POST http://localhost:8080/api/v1/authors
Content-Type: application/json
{
  "name": "Имя автора"
}
```

### AI Service (Port 8081)

```bash
# Проверка здоровья сервиса
GET http://localhost:8081/api/health

# Предсказание успеваемости
POST http://localhost:8081/api/predict
Content-Type: application/json
{
  "feature1": 85,
  "feature2": 90,
  "feature3": 78
}
```

## 🧪 Тестирование через Web UI

1. Откройте http://localhost:3000
2. Проверьте статус всех сервисов
3. Используйте вкладки для тестирования разных API:
   - **📚 Bookstore** - тестирование API книг и авторов
   - **🤖 AI Service** - тестирование AI предсказаний
   - **➕ Создание** - создание новых записей

## 📊 Тестовые данные

### Авторы (создаются автоматически):
1. Isaac Asimov
2. Arthur C. Clarke
3. J.R.R. Tolkien
4. J.K. Rowling

### Книги (создаются автоматически):
1. Foundation (Isaac Asimov)
2. I, Robot (Isaac Asimov)
3. 2001: A Space Odyssey (Arthur C. Clarke)
4. The Hobbit (J.R.R. Tolkien)
5. The Lord of the Rings (J.R.R. Tolkien)
6. Harry Potter and the Philosopher's Stone (J.K. Rowling)

## 🛠️ Технологии

### Backend
- **Spring Boot 3.1.1** - основной фреймворк
- **Spring Data JPA** - работа с базой данных
- **PostgreSQL** - реляционная база данных
- **ModelMapper** - маппинг между DTO и сущностями

### AI Service
- **CatBoost** - алгоритм машинного обучения
- **Spring Boot 3.2.0** - веб-фреймворк
- **H2 Database** - встроенная база данных

### Frontend
- **HTML5/CSS3** - веб-интерфейс
- **JavaScript (ES6+)** - интерактивность
- **Nginx** - веб-сервер

### Infrastructure
- **Docker** - контейнеризация
- **Docker Compose** - оркестрация контейнеров
- **Maven** - сборка проектов

## 🏗️ Архитектура

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Web UI        │    │  Bookstore      │    │   AI Service    │
│   (Port 3000)   │    │  (Port 8080)    │    │  (Port 8081)    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
                    ┌─────────────────┐
                    │   PostgreSQL    │
                    │   (Port 5432)   │
                    └─────────────────┘
```

## 🐛 Устранение неполадок

### Проблемы с Docker
```bash
# Остановить все контейнеры
docker-compose -f docker-compose-combined.yml down

# Пересобрать образы
docker-compose -f docker-compose-combined.yml up --build -d

# Посмотреть логи
docker-compose -f docker-compose-combined.yml logs bookstore-service
docker-compose -f docker-compose-combined.yml logs ai-service
```

### Проблемы с портами
- Убедитесь, что порты 8080, 8081, 3000, 5432 свободны
- Остановите другие приложения на этих портах

### Проблемы с базой данных
```bash
# Проверить статус PostgreSQL
docker-compose -f docker-compose-combined.yml logs postgres-db

# Подключиться к базе данных
docker exec -it postgres-db psql -U postgres -d spring_data_basic
```

## 📈 Мониторинг

```bash
# Статус всех контейнеров
docker-compose -f docker-compose-combined.yml ps

# Использование ресурсов
docker stats

# Логи в реальном времени
docker-compose -f docker-compose-combined.yml logs -f
```

## 🔧 Разработка

### Локальная разработка
1. Запустите PostgreSQL локально или через Docker
2. Запустите Bookstore Service в IDE
3. Запустите AI Service в IDE
4. Откройте `ui/index.html` в браузере

### Добавление новых сервисов
1. Создайте новый сервис в `docker-compose-combined.yml`
2. Добавьте соответствующие endpoints в Web UI
3. Обновите документацию

## 📝 Примечания

- Все сервисы используют общую сеть Docker `practice_network`
- База данных PostgreSQL сохраняет данные в именованном томе
- Web UI автоматически проверяет статус всех сервисов каждые 10 секунд
- Health checks настроены для всех сервисов
