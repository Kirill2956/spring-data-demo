# 🚀 Инструкция по запуску проекта Bookstore

## 📋 Требования

1. **Java 17+**
2. **PostgreSQL** (запущенная база данных)
3. **IntelliJ IDEA** или другая IDE с поддержкой Maven

## 🔧 Настройка базы данных

1. Убедитесь, что PostgreSQL запущен
2. Создайте базу данных `spring_data_basic`:
```sql
CREATE DATABASE spring_data_basic;
```

3. Настройки подключения в `application.properties`:
   - URL: `jdbc:postgresql://localhost:5432/spring_data_basic`
   - Username: `postgres`
   - Password: `postgres`

## 🏃‍♂️ Запуск в IDE

### IntelliJ IDEA:
1. Откройте проект (`SuperMarketDemo/pom.xml`)
2. Дождитесь загрузки зависимостей Maven
3. Найдите класс `BookstoreApplication.java`
4. Нажмите правой кнопкой → "Run 'BookstoreApplication'"

### Eclipse:
1. Import → Existing Maven Projects
2. Выберите папку `SuperMarketDemo`
3. Run As → Java Application → `BookstoreApplication`

## 🌐 API Endpoints

После запуска приложение будет доступно по адресу: `http://localhost:8080`

### Книги:
- `GET /api/v1/books` - все книги
- `POST /api/v1/books` - создать книгу
- `GET /api/v1/books/{id}` - книга по ID
- `PUT /api/v1/books/{id}` - обновить книгу
- `DELETE /api/v1/books/{id}` - удалить книгу

### Авторы:
- `GET /api/v1/authors` - все авторы
- `POST /api/v1/authors` - создать автора
- `GET /api/v1/authors/{id}` - автор по ID

## 📦 Тестовые данные

При запуске автоматически создаются:
- 4 автора (Isaac Asimov, Arthur C. Clarke, J.R.R. Tolkien, J.K. Rowling)
- 6 книг

## 🔍 Проверка работы

```bash
curl http://localhost:8080/api/v1/books
curl http://localhost:8080/api/v1/authors
```

## 🐛 Возможные проблемы

1. **Ошибка подключения к БД**: проверьте, что PostgreSQL запущен
2. **Port already in use**: остановите другие приложения на порту 8080
3. **Compilation errors**: убедитесь, что используется Java 17+
