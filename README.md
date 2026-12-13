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

 # Запуск приложения 1 этап:
1) В IDE открыть проект homework как Maven-проект и запустить класс "com.example.homework.HomeworkApplication" (правой кнопкой по файлу -> Run File).
2) API доступен на "http://localhost:8080/api/users" (в браузере откроется JSON-массив, по умолчанию "[]")

 # Запуск приложения 2 этап:
1) В IDE открыть проект notification-service как Maven-проект и запустить класс "com.example.notification.NotificationApplication" (правой кнопкой -> Run File).
2) Проверка: при создании/удалении пользователя через homework в консоли появляется "Получено событие из Kafka: CREATE/DELETE для <email>", а письмо приходит в MailHog.

# Swagger UI:

После запуска homework доступна интерактивная документация API: http://localhost:8080/swagger-ui/index.html
JSON-спецификация OpenAPI: http://localhost:8080/v3/api-docs
Из Swagger UI можно выполнять запросы напрямую (кнопка Try it out).

 # Команды:

- "GET /api/users" - список пользователей
- "GET /api/users/{id}" - получить пользователя по id (404, если не найден)
- "POST /api/users" - создать пользователя (JSON: name, email, age; поле id передавать не нужно, оно генерируется сервером)
- "PUT /api/users/{id}" - обновить пользователя
- "DELETE /api/users/{id}" - удалить пользователя (ответ 204)

 # Примеры проверки API (curl):

- Получить список пользователей: curl http://localhost:8080/api/users
- Получить пользователя по id: curl http://localhost:8080/api/users/1
- Создать пользователя: curl -X POST http://localhost:8080/api/users -H "Content-Type: application/json" -d "{\"name\":\"Anna\",\"email\":\"anna@mail.com\",\"age\":25}"
- Обновить пользователя: curl -X PUT http://localhost:8080/api/users/1 -H "Content-Type: application/json" -d "{\"name\":\"Anna2\",\"email\":\"anna2@mail.com\",\"age\":26}"
- Удалить пользователя: curl -X DELETE http://localhost:8080/api/users/1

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