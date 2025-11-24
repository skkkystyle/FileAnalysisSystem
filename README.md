# File Analysis System — Документация

## Описание проекта

Проект представляет собой микросервисную систему, которая позволяет:
- Загружать текстовые файлы студентами
- Анализировать их: считать количество слов, символов, предложений
- Генерировать "облако слов"
- Хранить данные в PostgreSQL

## Архитектура

Система состоит из следующих компонентов:

1. **file-storage-service** — хранение загруженных файлов
2. **file-analysis-service** — анализ текста, генерация облака слов
3. **api-gateway** — единая точка входа в систему
4. **PostgreSQL** — база данных
5. **Docker Compose** — оркестрация контейнеров
6. **Swagger UI** — документация и тестирование API

## Технологии

- Java 17
- Spring Boot 3.4.5
- Spring Cloud Gateway
- Docker + Docker Compose
- PostgreSQL
- Swagger / OpenAPI
- QuickChart Word Cloud API

## Установка и запуск

### Требования:
- JDK 17
- Maven
- Docker и Docker Compose

### Шаги:
1. Собрать каждый из микросервисов (apigateway, filestorage, fileanalysis) проекта командой:
   ```bash
   mvn clean package
   
2. Запустить через Docker Compose из корневой директории:
    ```bash
   docker-compose up --build

3. Описание API доступно по ссылке:
   ```bash
   http://localhost:8080/swagger-ui/index.html