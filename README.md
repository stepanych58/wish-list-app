# wish-list-app

Приложение для ведения списка желаний на Spring Boot.

## Стек технологий

- Java 17
- Spring Boot 4.1.3 (Spring Web MVC)
- Maven
- JUnit 5, AssertJ

## Сборка и запуск

```bash
# Запуск тестов
mvn test

# Запуск приложения (http://localhost:8080)
mvn spring-boot:run

# Сборка исполняемого jar
mvn package
java -jar target/wish-list-app-1.0-SNAPSHOT.jar
```

## Структура проекта

```
src/main/java/ru/otus/msa/delivery/
├── WishListApplication.java    # Точка входа
└── config/AppConfig.java       # Конфигурация бинов

src/main/resources/
└── application.yml             # Настройки приложения
```
