# Репозиторий для домашних заданий.

Этот проект представляет собой последовательный сборник выполненных домашних заданий.

 # Требования

- Установить Java JDK 8 (или 11/17).
- Установить Docker (любая актуальная версия).
- Проверить версию Java, ввести в командной строке "java -version" (должна быть 1.8.x или выше).
- Запустить Docker и дождаться снизу слева статуса "Engine running".

 # Запуск всей системы через Docker (основной способ):

1) В корне репозитория выполнить: `docker compose up -d --build`
   (первый запуск долгий - Maven скачает зависимости и соберёт образы всех сервисов).
2) Проверить: `docker compose ps` - все 9 сервисов должны быть в статусе Up:
   postgres, zookeeper, kafka, mailhog, config-server, eureka-server,
   notification-service, homework, api-gateway.
3) Подождать 1-2 минуты: сервисы стартуют и регистрируются в Eureka.
4) MailHog доступен в браузере: http://localhost:8025
5) Важно! База доступна на порту 5433 (внутри контейнера - 5432).
6) Данные базы сохраняются между запусками. Полный сброс базы и Kafka:
   `docker compose down -v`, затем снова `docker compose up -d --build`.

 # Альтернативный запуск: инфраструктура в Docker + сервисы из IDE:

1) В корне репозитория выполнить `docker compose up -d postgres zookeeper kafka mailhog` - только инфраструктура.
2) Запустить сервисы из IDE в следующем порядке "config-server" -> "eureka-server" -> "notification-service" -> "homework" -> "api-gateway":
   - config-server: класс `com.example.config.server.ConfigServerApplication` (правой кнопкой по файлу -> Run File);
   - eureka-server: класс `com.example.eureka.server.EurekaServerApplication`;
   - notification-service: класс `com.example.notification.NotificationApplication`;
   - homework: класс `com.example.homework.HomeworkApplication`;
   - api-gateway: класс `com.example.api.gateway.ApiGatewayApplication`.

Важно: не запускайте один и тот же сервис одновременно из IDE и из Docker - они конфликтуют за порт.

 # Swagger UI:

Интерактивная документация API:
- напрямую от сервиса: http://localhost:8080/swagger-ui/index.html
- через gateway: http://localhost:8081/homework/swagger-ui/index.html

JSON-спецификация OpenAPI: http://localhost:8081/homework/v3/api-docs
Из Swagger UI можно выполнять запросы напрямую (кнопка Try it out).
Все запросы идут через api-gateway на порт 8081 с префиксом "/homework".

 # Полезные ссылки (после запуска всех сервисов):

- Eureka (список сервисов и их статус): http://localhost:8761
- Config Server (JSON с конфигурацией для homework): http://localhost:8888/homework/default
- Проверка Config Server через gateway: http://localhost:8081/homework/api/config-info
  (должна появиться надпись "Configuration from Spring Cloud Config Server works!")
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- MailHog (просмотр писем): http://localhost:8025

 # Команды:

(все команды ниже идут с префиксом "/homework" при обращении через gateway: http://localhost:8081/homework/api/...)
- "GET /api/users" - список пользователей
- "GET /api/users/{id}" - получить пользователя по id (404, если не найден)
- "POST /api/users" - создать пользователя (JSON: name, email, age; поле id передавать не нужно, оно генерируется сервером)
- "PUT /api/users/{id}" - обновить пользователя
- "DELETE /api/users/{id}" - удалить пользователя (ответ 204)

 # Примеры проверки API (curl):

- Получить список пользователей: `curl http://localhost:8081/homework/api/users`
- Получить пользователя по id: `curl http://localhost:8081/homework/api/users/1`
- Создать пользователя: `curl -X POST http://localhost:8081/homework/api/users -H "Content-Type: application/json" -d "{\"name\":\"Anna\",\"email\":\"anna@mail.com\",\"age\":25}"`
- Обновить пользователя: `curl -X PUT http://localhost:8081/homework/api/users/1 -H "Content-Type: application/json" -d "{\"name\":\"Anna2\",\"email\":\"anna2@mail.com\",\"age\":26}"`
- Удалить пользователя: `curl -X DELETE http://localhost:8081/homework/api/users/1`

 # Остановка системы:

- Из корня репозитория: `docker compose down` (данные базы сохраняются).
- Запустить снова: `docker compose up -d` (без `--build`, если код не менялся).
- Пересобрать один сервис после правок кода: `docker compose up -d --build homework` (подставьте нужное имя сервиса).

 # Типовые проблемы:

- "ports are not available" / "Port 8080 was already in use" - порт занят другим процессом или сервис уже запущен из IDE; остановите дубликат.
- "Connection refused" при старте - инфраструктура не запущена; выполните в корне репозитория `docker compose up -d`.
- Красные подчёркивания в IDE после клонирования - выполните "Очистить и собрать" (Clean and Build), Maven скачает зависимости.
- Сервис не появляется в Eureka - подождите 1-2 минуты; проверьте логи: `docker compose logs <имя-сервиса> --tail 50`.
- Письма не приходят в MailHog - не запущен notification-service или Kafka; проверьте `docker compose ps` и `docker compose logs notification-service --tail 50`.
- Контейнер kafka в статусе Exited с ошибкой "KeeperErrorCode = NodeExists" - устаревшее состояние Zookeeper; выполните `docker compose down -v` и заново `docker compose up -d --build`.
- Тесты notification-service не требуют запущенных Docker и MailHog - они используют встроенный тестовый сервер.
