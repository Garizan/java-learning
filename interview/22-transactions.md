# SQL Transactions и ACID

[Вернуться к содержанию](../README.md)

## 1. Что такое транзакция?

<details>
<summary>Показать ответ</summary>

Логическая единица работы с базой данных,
объединяющая несколько операций.

Все изменения подтверждаются или отменяются вместе.

```sql
BEGIN;

UPDATE products
SET stock = stock - 1
WHERE id = 1;

COMMIT;
```

</details>

## 2. Что такое ACID?

<details>
<summary>Показать ответ</summary>

Четыре основных свойства транзакций:

- Atomicity — атомарность.
- Consistency — согласованность.
- Isolation — изолированность.
- Durability — долговечность.

</details>

## 3. Что такое Atomicity?

<details>
<summary>Показать ответ</summary>

Атомарность.

Все операции транзакции выполняются полностью
или их изменения отменяются.

Принцип: всё или ничего.

</details>

## 4. Что такое Consistency?

<details>
<summary>Показать ответ</summary>

Согласованность.

Транзакция должна сохранять установленные
ограничения и правила целостности данных.

Например:

```sql
CHECK (stock >= 0)
```

</details>

## 5. Что такое Isolation?

<details>
<summary>Показать ответ</summary>

Изолированность.

Определяет взаимодействие одновременно
выполняемых транзакций и видимость изменений.

</details>

## 6. Что такое Durability?

<details>
<summary>Показать ответ</summary>

Долговечность.

Подтверждённые изменения сохраняются после сбоя
при штатных гарантиях надёжности базы данных.

PostgreSQL использует механизм WAL.

</details>

## 7. Чем COMMIT отличается от ROLLBACK?

<details>
<summary>Показать ответ</summary>

COMMIT подтверждает изменения.

ROLLBACK отменяет неподтверждённые изменения.

</details>

## 8. Что такое SAVEPOINT?

<details>
<summary>Показать ответ</summary>

Точка сохранения внутри транзакции.

Позволяет отменить часть изменений.

```sql
BEGIN;

SAVEPOINT point1;

UPDATE products
SET stock = stock - 1
WHERE id = 1;

ROLLBACK TO SAVEPOINT point1;

COMMIT;
```

</details>

## 9. Что такое Dirty Read?

<details>
<summary>Показать ответ</summary>

Чтение изменений другой транзакции,
которые ещё не были подтверждены.

PostgreSQL не допускает Dirty Read.

</details>

## 10. Что такое Non-repeatable Read?

<details>
<summary>Показать ответ</summary>

Повторное чтение одной записи возвращает
другое значение из-за подтверждённого
изменения другой транзакцией.

</details>

## 11. Что такое Phantom Read?

<details>
<summary>Показать ответ</summary>

Повторный запрос по условию возвращает
другой набор строк из-за конкурентных изменений.

</details>

## 12. Что такое Lost Update?

<details>
<summary>Показать ответ</summary>

Потерянное обновление.

Одна транзакция перезаписывает результат
конкурентного обновления другой транзакции.

</details>

## 13. Какие существуют уровни изоляции?

<details>
<summary>Показать ответ</summary>

- READ UNCOMMITTED
- READ COMMITTED
- REPEATABLE READ
- SERIALIZABLE

В PostgreSQL READ UNCOMMITTED работает
как READ COMMITTED.

</details>

## 14. Какой уровень изоляции используется в PostgreSQL по умолчанию?

<details>
<summary>Показать ответ</summary>

READ COMMITTED.

```sql
SHOW transaction_isolation;
```

</details>

## 15. Что такое MVCC?

<details>
<summary>Показать ответ</summary>

Multiversion Concurrency Control.

Механизм управления конкурентным доступом
с использованием версий строк и снимков данных.

</details>

## 16. Для чего используется SELECT FOR UPDATE?

<details>
<summary>Показать ответ</summary>

Для блокировки выбранных строк
от конфликтующих операций других транзакций.

```sql
BEGIN;

SELECT *
FROM products
WHERE id = 1
FOR UPDATE;

COMMIT;
```

</details>

## 17. Что такое Deadlock?

<details>
<summary>Показать ответ</summary>

Взаимная блокировка.

Транзакции циклически ожидают ресурсы,
удерживаемые друг другом.

PostgreSQL обнаруживает deadlock
и отменяет одну из конфликтующих транзакций.

</details>

## 18. Как уменьшить вероятность Deadlock?

<details>
<summary>Показать ответ</summary>

- Блокировать ресурсы в одинаковом порядке.
- Делать транзакции короткими.
- Избегать долгих операций внутри транзакций.
- Обрабатывать временные конфликты.

</details>

## 19. Что делает @Transactional?

<details>
<summary>Показать ответ</summary>

Определяет границу транзакции в Spring.

```java
@Transactional
public void createOrder() {
    // Business logic
}
```

При стандартных настройках RuntimeException
и Error приводят к откату транзакции.

</details>

## 20. Чем отличаются Optimistic и Pessimistic Locking?

<details>
<summary>Показать ответ</summary>

Optimistic Locking обнаруживает конфликт
при конкурентном изменении данных.

В JPA может использоваться:

```java
@Version
private Long version;
```

Pessimistic Locking заранее запрашивает
блокировку записи.

```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
```

</details>
