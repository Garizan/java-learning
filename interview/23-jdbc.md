# JDBC — Java Database Connectivity

[Вернуться к содержанию](../README.md)

## 1. Что такое JDBC?

<details>
<summary>Показать ответ</summary>

Java Database Connectivity — стандартный Java API
для взаимодействия с реляционными базами данных.

</details>

## 2. Что такое JDBC Driver?

<details>
<summary>Показать ответ</summary>

Реализация JDBC API для конкретной базы данных.

Например, PostgreSQL JDBC Driver.

</details>

## 3. Что такое DriverManager?

<details>
<summary>Показать ответ</summary>

Класс для получения подключения к базе данных.

```java
Connection connection =
        DriverManager.getConnection(url, user, password);
```

</details>

## 4. Что такое Connection?

<details>
<summary>Показать ответ</summary>

Интерфейс, представляющий соединение с базой данных.

Используется для выполнения запросов
и управления транзакциями.

</details>

## 5. Чем Statement отличается от PreparedStatement?

<details>
<summary>Показать ответ</summary>

Statement выполняет обычные SQL-запросы.

PreparedStatement поддерживает параметризованные
запросы и защищает значения параметров
от SQL Injection.

```java
PreparedStatement statement =
        connection.prepareStatement(
                "SELECT * FROM products WHERE id = ?"
        );

statement.setLong(1, 5L);
```

</details>

## 6. Что такое ResultSet?

<details>
<summary>Показать ответ</summary>

Объект, представляющий результат SQL-запроса.

Позволяет читать строки и значения столбцов.

```java
while (resultSet.next()) {
    System.out.println(
            resultSet.getString("name")
    );
}
```

</details>

## 7. Что делает ResultSet.next()?

<details>
<summary>Показать ответ</summary>

Перемещает курсор на следующую строку.

Возвращает true, если строка существует,
иначе false.

</details>

## 8. С какого числа начинается нумерация параметров JDBC?

<details>
<summary>Показать ответ</summary>

С единицы.

```java
statement.setString(1, "Laptop");
statement.setInt(2, 10);
```

</details>

## 9. Чем executeQuery отличается от executeUpdate?

<details>
<summary>Показать ответ</summary>

executeQuery возвращает ResultSet.

executeUpdate возвращает количество затронутых
строк или 0 для некоторых команд.

Обычно executeQuery используется для SELECT,
а executeUpdate — для INSERT, UPDATE и DELETE.

</details>

## 10. Что такое SQL Injection?

<details>
<summary>Показать ответ</summary>

Уязвимость, при которой пользовательский ввод
может изменить структуру SQL-запроса.

</details>

## 11. Как защититься от SQL Injection?

<details>
<summary>Показать ответ</summary>

Использовать PreparedStatement
и параметризованные SQL-запросы.

```java
String sql =
        "SELECT * FROM users WHERE email = ?";

PreparedStatement statement =
        connection.prepareStatement(sql);

statement.setString(1, email);
```

Динамические имена таблиц и столбцов
необходимо проверять отдельно.

</details>

## 12. Что такое try-with-resources?

<details>
<summary>Показать ответ</summary>

Механизм автоматического закрытия ресурсов,
реализующих AutoCloseable.

```java
try (Connection connection =
             dataSource.getConnection()) {

    // Database operations

}
```

</details>

## 13. Что такое SQLException?

<details>
<summary>Показать ответ</summary>

Checked Exception, возникающее при ошибках
взаимодействия с базой данных.

</details>

## 14. Что такое DAO?

<details>
<summary>Показать ответ</summary>

Data Access Object.

Паттерн, отделяющий работу с источником данных
от бизнес-логики приложения.

```java
public interface ProductDao {

    List<Product> findAll() throws SQLException;

    Optional<Product> findById(Long id)
            throws SQLException;
}
```

</details>

## 15. Что такое autoCommit?

<details>
<summary>Показать ответ</summary>

Режим, при котором каждый завершённый
SQL-оператор автоматически подтверждается.

</details>

## 16. Как управлять транзакциями в JDBC?

<details>
<summary>Показать ответ</summary>

Отключить автоматическое подтверждение,
выполнить операции через одно подключение,
затем вызвать commit или rollback.

```java
connection.setAutoCommit(false);

try {
    // SQL operations
    connection.commit();

} catch (SQLException | RuntimeException e) {
    connection.rollback();
    throw e;
}
```

</details>

## 17. Что такое Connection Pool?

<details>
<summary>Показать ответ</summary>

Пул повторно используемых подключений
к базе данных.

Уменьшает затраты на создание
физических соединений.

</details>

## 18. Что такое HikariCP?

<details>
<summary>Показать ответ</summary>

Библиотека управления пулом JDBC-подключений.

Обычно используется Spring Boot по умолчанию
при стандартной JDBC/JPA-конфигурации.

</details>

## 19. Чем DriverManager отличается от DataSource?

<details>
<summary>Показать ответ</summary>

DriverManager предоставляет базовый механизм
получения подключения.

DataSource является более гибким источником
подключений и может поддерживать Connection Pool.

</details>

## 20. Чем JDBC отличается от Hibernate?

<details>
<summary>Показать ответ</summary>

JDBC — низкоуровневый Java API
для выполнения SQL-запросов.

Hibernate — ORM, автоматизирующий
преобразование Java-объектов
в записи базы данных.

Hibernate использует JDBC.

</details>

## 21. Что такое JdbcTemplate?

<details>
<summary>Показать ответ</summary>

Класс Spring, упрощающий работу с JDBC.

Управляет ресурсами, выполнением запросов
и преобразованием исключений.

</details>

## 22. Как получить сгенерированный ID после INSERT?

<details>
<summary>Показать ответ</summary>

Использовать RETURN_GENERATED_KEYS
и getGeneratedKeys().

```java
PreparedStatement statement =
        connection.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS
        );
```

В PostgreSQL также можно использовать
INSERT ... RETURNING id.

</details>
