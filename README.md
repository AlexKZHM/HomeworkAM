Установить Java JDK 8 (или 11/17).
Установить Docker любая актуальная версия.
Проверить версию Java, ввести в командной строке "java -version" (должна быть 1.8.x или выше).
Запустить Docker дождаться снизу слева статуса "Engine running".
Поднять базу данных в командной строке командой "docker run --name homework-postgres -e POSTGRES_PASSWORD=secret -e POSTGRES_DB=homework -p 5433:5432 -d postgres:15".
Если выходит ошибка «The container name "/homework-postgres" is already in use» то введите "docker start homework-postgres" для запуска существующего контейнера.
Важно! База данных будет доступна на порту 5433. Убедитесь, что в файле src/main/resources/hibernate.cfg.xml указан именно этот порт.
Открыть проект в IDE как Maven-проект. При первой сборке IDE автоматически скачает все необходимые библиотеки.
Запустить приложение: класс "Main"
Для запуска тестов в командной строке выполнить команду "mvn verify" или в IDE нажать правой кнопкой по проекту и выбрать тестирование

Остановить базу: "docker stop homework-postgres".
Запустить снова: "docker start homework-postgres".
Проверка, что база поднялась: "docker ps".
Данные сохраняются между запусками.
.
