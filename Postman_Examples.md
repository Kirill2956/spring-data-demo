# Postman Examples для Spring Data Demo

## Базовый URL
```
http://localhost:8080
```

## 📦 ТОВАРЫ (Products)

### GET - Получить все товары
```
GET http://localhost:8080/api/products
```

### GET - Получить товар по ID
```
GET http://localhost:8080/api/products/1
```

### POST - Создать новый товар
```
POST http://localhost:8080/api/products
Content-Type: application/json

{
    "name": "iPhone 16 Pro",
    "description": "Новый флагманский смартфон Apple",
    "price": 1199.99,
    "stockQuantity": 25,
    "rating": 4.9,
    "category": {
        "id": 1,
        "name": "Электроника"
    }
}
```

### PUT - Обновить товар
```
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
    "name": "iPhone 15 Pro (Updated)",
    "description": "Обновленное описание товара",
    "price": 999.99,
    "stockQuantity": 30,
    "rating": 4.8
}
```

### DELETE - Удалить товар
```
DELETE http://localhost:8080/api/products/1
```

### GET - Поиск товаров по названию
```
GET http://localhost:8080/api/products/search?name=iPhone
```

### GET - Поиск товаров по категории
```
GET http://localhost:8080/api/products/category/Электроника
```

### GET - Поиск товаров по диапазону цен
```
GET http://localhost:8080/api/products/price-range?minPrice=100&maxPrice=500
```

### GET - Топ товары по рейтингу
```
GET http://localhost:8080/api/products/top-rated?limit=5
```

## 📂 КАТЕГОРИИ (Categories)

### GET - Получить все категории
```
GET http://localhost:8080/api/categories
```

### GET - Получить категорию по ID
```
GET http://localhost:8080/api/categories/1
```

### POST - Создать новую категорию
```
POST http://localhost:8080/api/categories
Content-Type: application/json

{
    "name": "Игрушки",
    "description": "Детские игрушки и развивающие игры"
}
```

### PUT - Обновить категорию
```
PUT http://localhost:8080/api/categories/1
Content-Type: application/json

{
    "name": "Электроника (Updated)",
    "description": "Обновленное описание категории"
}
```

### DELETE - Удалить категорию
```
DELETE http://localhost:8080/api/categories/1
```

### GET - Получить товары категории
```
GET http://localhost:8080/api/categories/1/products
```

## 🏢 ПОСТАВЩИКИ (Suppliers)

### GET - Получить всех поставщиков
```
GET http://localhost:8080/api/suppliers
```

### GET - Получить поставщика по ID
```
GET http://localhost:8080/api/suppliers/1
```

### POST - Создать нового поставщика
```
POST http://localhost:8080/api/suppliers
Content-Type: application/json

{
    "name": "NewTech Solutions",
    "contactPerson": "Иван Петров",
    "contractDate": "2025-01-15"
}
```

### PUT - Обновить поставщика
```
PUT http://localhost:8080/api/suppliers/1
Content-Type: application/json

{
    "name": "TechCorp (Updated)",
    "contactPerson": "John Smith (Updated)",
    "contractDate": "2020-03-15"
}
```

### DELETE - Удалить поставщика
```
DELETE http://localhost:8080/api/suppliers/1
```

### GET - Получить товары поставщика
```
GET http://localhost:8080/api/suppliers/1/products
```

## 👥 КЛИЕНТЫ (Customers)

### GET - Получить всех клиентов
```
GET http://localhost:8080/api/customers
```

### GET - Получить клиента по ID
```
GET http://localhost:8080/api/customers/1
```

### POST - Создать нового клиента
```
POST http://localhost:8080/api/customers
Content-Type: application/json

{
    "name": "Александр Иванов",
    "registrationDate": "2025-01-15",
    "profile": {
        "email": "alex.ivanov@example.com",
        "password": "SecurePass123",
        "phoneNumber": "(555)-123-4567",
        "address": "ул. Новая, 10"
    }
}
```

### PUT - Обновить клиента
```
PUT http://localhost:8080/api/customers/1
Content-Type: application/json

{
    "name": "Алексей Петров (Updated)",
    "registrationDate": "2023-01-15"
}
```

### DELETE - Удалить клиента
```
DELETE http://localhost:8080/api/customers/1
```

## 👤 ПРОФИЛИ КЛИЕНТОВ (Customer Profiles)

### GET - Получить все профили
```
GET http://localhost:8080/api/customer-profiles
```

### GET - Получить профиль по ID
```
GET http://localhost:8080/api/customer-profiles/1
```

### POST - Создать новый профиль
```
POST http://localhost:8080/api/customer-profiles
Content-Type: application/json

{
    "email": "new.user@example.com",
    "password": "NewPassword123",
    "phoneNumber": "(555)-999-8888",
    "address": "пр. Новый, 25"
}
```

### PUT - Обновить профиль
```
PUT http://localhost:8080/api/customer-profiles/1
Content-Type: application/json

{
    "email": "alice.smith@example.com",
    "password": "UpdatedPassword123",
    "phoneNumber": "(555)-123-4567",
    "address": "ул. Ленина, 1 (Updated)"
}
```

### DELETE - Удалить профиль
```
DELETE http://localhost:8080/api/customer-profiles/1
```

## 🔧 ТЕСТОВЫЕ ЗАПРОСЫ

### GET - Проверка здоровья приложения
```
GET http://localhost:8080/api/test/health
```

### GET - Получить статистику
```
GET http://localhost:8080/api/test/stats
```

## 📝 Примечания для Postman

1. **Убедитесь, что приложение запущено** на порту 8080
2. **Используйте Content-Type: application/json** для POST/PUT запросов
3. **ID товаров, категорий, поставщиков** начинаются с 1
4. **Даты** используйте в формате YYYY-MM-DD
5. **Цены** указывайте в формате decimal (например: 999.99)

## 🚀 Быстрый старт

1. Запустите Spring Boot приложение
2. Импортируйте эти запросы в Postman
3. Начните с GET запросов для получения данных
4. Используйте POST запросы для создания новых записей
5. Проверьте результаты через GET запросы
