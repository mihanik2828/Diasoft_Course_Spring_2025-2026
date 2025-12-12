# Ключевые особенности реализации:
Объектная модель - Все сущности представлены классами (Question, Answer, Student)

SRP (Single Responsibility Principle) - Каждый класс решает одну задачу

XML контекст - Все зависимости настроены в application-context.xml

IoC контейнер - Spring Framework управляет зависимостями

Захардкоженный путь - В XML: <constructor-arg value="questions.csv"/>

Чтение как ресурса - Используется ClassPathResource

Нет Scanner в контексте - Scanner создается внутри ConsoleUtil

Английский язык - Все сообщения на английском

Юнит-тесты - Есть тест для QuestionService

Сборка и запуск:
bash
# Сборка
mvn clean package

# Запуск
java -jar target/student-testing-1.0-SNAPSHOT-jar-with-dependencies.jar