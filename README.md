*Требования:
1) Установить Java JDK 8 (или 11/17).
2) Установить Docker любая актуальная версия.
3) Проверить версию Java, ввести в командной строке "java -version" (должна быть 1.8.x или выше).
4) Запустить Docker дождаться снизу слева статуса "Engine running".

*Запуск базы данных:
1) Поднять базу в командной строке:
docker run --name homework-postgres -e POSTGRES_PASSWORD=secret -e POSTGRES_DB=homework -p 5433:5432 -d postgres:15
2) Если выходит ошибка "The container name "/homework-postgres" is already in use"
ввести "docker start homework-postgres" для запуска существующего контейнера.
3) Проверить, что база поднялась: "docker ps" (контейнер должен быть в списке).
4) Важно! База доступна на порту 5433. Настройки подключения указаны в файле
"src/main/resources/application.properties" - порт там должен быть 5433.
5) Данные сохраняются между запусками.

*Запуск Kafka и MailHog (для notification-service):
1) В папке notification-service выполнить: docker compose up -d
2) Проверить: "docker ps" - в списке должны быть kafka, zookeeper и mailhog.
3) MailHog доступен в браузере: http://localhost:8025

*Запуск приложения 1 этап:
1) В IDE открыть проект homework как Maven-проект и запустить класс
"com.example.homework.HomeworkApplication" (правой кнопкой по файлу -> Run File).
2) API доступен на "http://localhost:8080/api/users" (в браузере откроется JSON-массив, по умолчанию "[]")

*Запуск приложения 2 этап:
1) В IDE открыть проект notification-service как Maven-проект и запустить класс
"com.example.notification.NotificationApplication" (правой кнопкой -> Run File).
2) Проверка: при создании/удалении пользователя через homework в консоли появляется
"Получено событие из Kafka: CREATE/DELETE для <email>", а письмо приходит в MailHog.

*Команды:

- "GET /api/users" - список пользователей
- "GET /api/users/{id}" - получить пользователя по id (404, если не найден)
- "POST /api/users" - создать пользователя (JSON: name, email, age)
- "PUT /api/users/{id}" - обновить пользователя
- "DELETE /api/users/{id}" - удалить пользователя (ответ 204)

*Примеры проверки API (curl):
Пока приложение запущено, открыть вторую консоль и выполнить:

*Получить список пользователей:
curl http://localhost:8080/api/users

*Получить пользователя по id:
curl http://localhost:8080/api/users/1

*Создать пользователя:
curl -X POST http://localhost:8080/api/users -H "Content-Type: application/json" -d "{\"name\":\"Anna\",\"email\":\"anna@mail.com\",\"age\":25}"

*Обновить пользователя:
curl -X PUT http://localhost:8080/api/users/1 -H "Content-Type: application/json" -d "{\"name\":\"Anna2\",\"email\":\"anna2@mail.com\",\"age\":26}"

*Удалить пользователя:
curl -X DELETE http://localhost:8080/api/users/1

*Запуск тестов:
Перед тестами остановить приложение, чтобы порт 8080 был свободен.
В IDE: правой кнопкой по проекту -> Test (Тестировать).

*Остановка базы:
- Остановить: "docker stop homework-postgres"
- Запустить снова: "docker start homework-postgres"
- Проверить статус: "docker ps"

*Остановка Kafka и MailHog:
- Остановить: в папке notification-service выполнить "docker compose down"
- Запустить снова: "docker compose up -d"

*Типовые проблемы:
- "Port 8080 was already in use" - приложение ещё запущено в другой консоли; найдите и остановите его.
- "Connection refused" при старте - база не запущена; выполните "docker start homework-postgres".
- Красные подчёркивания в IDE после клонирования - выполните "Очистить и собрать" (Clean and Build), Maven скачает зависимости.
- Письма не приходят в MailHog - не запущен notification-service или Kafka; проверь "docker ps" и лог notification-service.
- Тесты notification-service не требуют запущенных Docker и MailHog - они используют встроенный тестовый сервер.
