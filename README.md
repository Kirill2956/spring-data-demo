# Spring Data Demo

Spring Boot приложение для демонстрации работы с Spring Data JPA и PostgreSQL.

## Технологии

- Java 17
- Spring Boot 3.1.1
- Spring Data JPA
- PostgreSQL
- Maven
- Hibernate

## Функциональность

- Управление товарами (Products)
- Управление категориями (Categories)
- Управление поставщиками (Suppliers)
- Управление клиентами (Customers)
- Управление профилями клиентов (Customer Profiles)

## API Endpoints

### Товары
- `GET /api/v1/products` - получить все товары
- `POST /api/v1/products` - создать товар
- `GET /api/v1/products/{id}` - получить товар по ID
- `PUT /api/v1/products/{id}` - обновить товар
- `DELETE /api/v1/products/{id}` - удалить товар

### Категории
- `GET /api/v1/categories` - получить все категории
- `POST /api/v1/categories` - создать категорию
- `GET /api/v1/categories/{id}` - получить категорию по ID

### Поставщики
- `GET /api/v1/suppliers` - получить всех поставщиков
- `POST /api/v1/suppliers` - создать поставщика
- `GET /api/v1/suppliers/{id}` - получить поставщика по ID

### Клиенты
- `GET /api/v1/customers` - получить всех клиентов
- `POST /api/v1/customers` - создать клиента
- `GET /api/v1/customers/{id}` - получить клиента по ID

## Запуск

1. Убедитесь, что PostgreSQL запущен
2. Создайте базу данных `spring_data_basic`
3. Запустите приложение:
   ```bash
   mvn spring-boot:run
   ```
4. Приложение будет доступно на `http://localhost:8080`

## База данных

Приложение автоматически создает таблицы и заполняет их тестовыми данными при первом запуске.
