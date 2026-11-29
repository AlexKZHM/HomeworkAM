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

*Запуск приложения:
1) В IDE открыть проект как Maven-проект и запустить класс
"com.example.homework.HomeworkApplication" (правой кнопкой по файлу -> Run File).
2) После запуска API доступен на "http://localhost:8080/api/users" (в браузере откроется JSON-массив, по умолчанию "[]")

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

*Типовые проблемы:
- "Port 8080 was already in use" - приложение ещё запущено в другой консоли; найдите и остановите его.
- "Connection refused" при старте - база не запущена; выполните "docker start homework-postgres".
- Красные подчёркивания в IDE после клонирования - выполните "Очистить и собрать" (Clean and Build), Maven скачает зависимости.
