# Репозиторий для домашних заданий.

Этот проект представляет собой последовательный сборник выполненных домашних заданий.

 # Требования:

- Установить Java JDK 8 (или 11/17).
- Установить Docker (любая актуальная версия).
- Проверить версию Java, ввести в командной строке "java -version" (должна быть 1.8.x или выше).
- Запустить Docker дождаться снизу слева статуса "Engine running".

 # Запуск инфраструктуры (база данных, Kafka и MailHog):

1) В папке notification-service выполнить: docker compose up -d
2) Проверить: "docker ps" - в списке должны быть postgres, kafka, zookeeper и mailhog.
3) MailHog доступен в браузере: http://localhost:8025
4) Важно! База доступна на порту 5433. Настройки подключения указаны в файле "src/main/resources/application.properties" - порт там должен быть 5433.
5) Данные базы сохраняются между запусками. Если нужно полностью сбросить базу и Kafka, выполнить "docker compose down -v" (удалит сохранённые данные).

 # Запуск приложений в 5 этапов "config-server" -> "eureka-server" -> "notification-service" -> "homework" -> "api-gateway":

1) В IDE открыть проект config-server как Maven-проект и запустить класс "com.example.config.server.ConfigServerApplication" (правой кнопкой по файлу -> Run File).
2) В IDE открыть проект eureka-server как Maven-проект и запустить класс  "com.example.eureka.server.EurekaServerApplication"(правой кнопкой по файлу -> Run File).
3) В IDE открыть проект notification-service как Maven-проект и запустить класс "com.example.notification.NotificationApplication" (правой кнопкой по файлу -> Run File).
4) В IDE открыть проект homework как Maven-проект и запустить класс "com.example.homework.HomeworkApplication" (правой кнопкой по файлу -> Run File).
5) В IDE открыть проект api-gateway как Maven-проект и запустить класс "com.example.api.gateway.ApiGatewayApplication" (правой кнопкой по файлу -> Run File).

# Swagger UI:

После запуска всех сервисов интерактивная документация API доступна через gateway: http://localhost:8081/homework/swagger-ui/index.html
JSON-спецификация OpenAPI: http://localhost:8081/homework/v3/api-docs
Из Swagger UI можно выполнять запросы напрямую (кнопка Try it out).
Все запросы идут через api-gateway на порт 8081 с префиксом "/homework".

 # Полезные ссылки (после запуска всех сервисов):

- Eureka (список сервисов и их статус): http://localhost:8761
- Config Server (JSON с конфигурацией для homework): http://localhost:8888/homework/default
- Проверка Config Server через gateway: http://localhost:8081/homework/api/config-info (должна появиться надпись "Configuration from Spring Cloud Config Server works!")
- Swagger UI (документация и тесты API): http://localhost:8081/homework/swagger-ui/index.html
- MailHog (просмотр писем): http://localhost:8025

 # Команды:

(все команды ниже идут с префиксом "/homework" при обращении через gateway: http://localhost:8081/homework/api/...)
- "GET /api/users" - список пользователей
- "GET /api/users/{id}" - получить пользователя по id (404, если не найден)
- "POST /api/users" - создать пользователя (JSON: name, email, age; поле id передавать не нужно, оно генерируется сервером)
- "PUT /api/users/{id}" - обновить пользователя
- "DELETE /api/users/{id}" - удалить пользователя (ответ 204)

 # Примеры проверки API (curl):

- Получить список пользователей: curl http://localhost:8081/homework/api/users
- Получить пользователя по id: curl http://localhost:8081/homework/api/users/1
- Создать пользователя: curl -X POST http://localhost:8081/homework/api/users -H "Content-Type: application/json" -d "{\"name\":\"Anna\",\"email\":\"anna@mail.com\",\"age\":25}"
- Обновить пользователя: curl -X PUT http://localhost:8081/homework/api/users/1 -H "Content-Type: application/json" -d "{\"name\":\"Anna2\",\"email\":\"anna2@mail.com\",\"age\":26}"
- Удалить пользователя: curl -X DELETE http://localhost:8081/homework/api/users/1

 # Остановка всей инфраструктуры:

- Остановить: в папке notification-service выполнить "docker compose down"
- Запустить снова: "docker compose up -d"
- Данные базы при этом сохраняются.

 # Типовые проблемы:

- "Port 8080 was already in use" - приложение ещё запущено в другой консоли; найдите и остановите его.
- "Connection refused" при старте - инфраструктура не запущена; выполните в папке notification-service "docker compose up -d".
- Красные подчёркивания в IDE после клонирования - выполните "Очистить и собрать" (Clean and Build), Maven скачает зависимости.
- Письма не приходят в MailHog - не запущен notification-service или Kafka; проверьте "docker ps" и лог notification-service.
- Контейнер kafka в статусе Exited с ошибкой "KeeperErrorCode = NodeExists" - устаревшее состояние Zookeeper; выполните "docker compose down -v" и заново "docker compose up -d".
- Тесты notification-service не требуют запущенных Docker и MailHog - они используют встроенный тестовый сервер.