# Урок №17. SQL и PostgreSQL

[Вернуться к содержанию](../README.md)

## Цель занятия

Изучение основ реляционных баз данных, проектирования
таблиц, ограничений целостности и CRUD-операций
с использованием PostgreSQL.

## Используемые технологии

- PostgreSQL
- SQL
- Docker
- DBeaver
- Java

## Изученные темы

- Relational Database
- Primary Key
- Foreign Key
- Constraints
- CRUD
- SELECT
- INSERT
- UPDATE
- DELETE
- WHERE
- ORDER BY
- LIMIT и OFFSET
- LIKE и ILIKE
- NULL

## Основные типы данных

| PostgreSQL | Java |
|---|---|
| INTEGER | Integer |
| BIGINT | Long |
| VARCHAR | String |
| TEXT | String |
| BOOLEAN | Boolean |
| NUMERIC | BigDecimal |
| DATE | LocalDate |
| TIMESTAMP | LocalDateTime |
| TIMESTAMPTZ | OffsetDateTime |
| UUID | UUID |

## Ограничения базы данных

| Ограничение | Назначение |
|---|---|
| PRIMARY KEY | Уникальная идентификация записи |
| FOREIGN KEY | Ссылочная целостность |
| NOT NULL | Обязательное значение |
| UNIQUE | Уникальность значения |
| CHECK | Проверка условия |
| DEFAULT | Значение по умолчанию |

## Пример создания таблицы

```sql
CREATE TABLE categories (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);
```

```sql
CREATE TABLE products (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    price NUMERIC(12, 2) NOT NULL CHECK (price > 0),
    stock INTEGER NOT NULL DEFAULT 0 CHECK (stock >= 0),
    category_id BIGINT NOT NULL REFERENCES categories(id)
);
```

## CRUD-операции

### Create

```sql
INSERT INTO categories (name)
VALUES ('Electronics');
```

### Read

```sql
SELECT *
FROM products
WHERE price > 100;
```

### Update

```sql
UPDATE products
SET stock = stock + 10
WHERE id = 1;
```

### Delete

```sql
DELETE FROM products
WHERE id = 1;
```

---

## Возможные вопросы на собеседовании

<details>
<summary><b>1. Что такое база данных?</b></summary>

Организованное хранилище данных, позволяющее
сохранять, получать и изменять информацию.

</details>

<details>
<summary><b>2. Чем SQL отличается от PostgreSQL?</b></summary>

SQL — язык структурированных запросов.

PostgreSQL — реляционная система управления
базами данных, использующая SQL.

</details>

<details>
<summary><b>3. Что такое Primary Key?</b></summary>

Первичный ключ уникально идентифицирует каждую
запись таблицы.

Не допускает повторяющихся значений и NULL.

</details>

<details>
<summary><b>4. Что такое Foreign Key?</b></summary>

Внешний ключ — ограничение, обеспечивающее
ссылочную целостность между таблицами.

```sql
FOREIGN KEY (category_id)
REFERENCES categories(id)
```

</details>

<details>
<summary><b>5. Чем PRIMARY KEY отличается от UNIQUE?</b></summary>

PRIMARY KEY:

- Один первичный ключ на таблицу.
- Не допускает NULL.
- Уникально идентифицирует запись.

UNIQUE:

- Может быть несколько ограничений на таблицу.
- Обеспечивает уникальность значений.
- В PostgreSQL по умолчанию допускает несколько NULL.

</details>

<details>
<summary><b>6. Что такое CRUD?</b></summary>

Четыре основные операции с данными:

| Операция | SQL |
|---|---|
| Create | INSERT |
| Read | SELECT |
| Update | UPDATE |
| Delete | DELETE |

</details>

<details>
<summary><b>7. Чем DELETE отличается от DROP TABLE?</b></summary>

DELETE удаляет строки, сохраняя структуру таблицы.

DROP TABLE удаляет саму таблицу вместе с её данными
при успешном выполнении команды.

</details>

<details>
<summary><b>8. Чем DELETE отличается от TRUNCATE?</b></summary>

DELETE может удалять отдельные записи
с использованием WHERE.

TRUNCATE удаляет все записи таблицы и обычно
работает быстрее при полном очищении.

TRUNCATE не поддерживает WHERE.

В PostgreSQL обе операции могут быть отменены
внутри незавершённой транзакции.

</details>

<details>
<summary><b>9. Чем WHERE отличается от ORDER BY?</b></summary>

WHERE фильтрует записи по условию.

ORDER BY сортирует результат запроса.

</details>

<details>
<summary><b>10. Чем LIKE отличается от ILIKE?</b></summary>

LIKE используется для поиска по шаблону
с учётом правил регистра применяемого сравнения.

ILIKE — расширение PostgreSQL для поиска
без учёта регистра.

```sql
SELECT *
FROM products
WHERE name ILIKE '%java%';
```

</details>

<details>
<summary><b>11. Как проверить значение на NULL?</b></summary>

Использовать IS NULL или IS NOT NULL.

```sql
SELECT *
FROM products
WHERE description IS NULL;
```

Сравнение через = NULL не даёт нужного результата.

</details>

<details>
<summary><b>12. Почему для денежных значений используется NUMERIC?</b></summary>

NUMERIC позволяет точно хранить десятичные числа
и избегать типичных ошибок чисел с плавающей точкой.

Аналог в Java — BigDecimal.

</details>

<details>
<summary><b>13. Что такое связь One-to-Many?</b></summary>

Связь, при которой одной записи первой таблицы
может соответствовать несколько записей второй.

Например, одна категория содержит много товаров.

</details>

<details>
<summary><b>14. Для чего используется CHECK?</b></summary>

Для проверки допустимости данных.

```sql
CHECK (price > 0)
```

Ограничение отклоняет записи с отрицательной
или нулевой ценой.

</details>

<details>
<summary><b>15. Для чего используются LIMIT и OFFSET?</b></summary>

LIMIT ограничивает количество возвращаемых записей.

OFFSET пропускает указанное количество записей.

Используются для пагинации.

```sql
SELECT *
FROM products
ORDER BY id
LIMIT 10 OFFSET 10;
```

</details>

<details>
<summary><b>16. Что произойдёт при UPDATE без WHERE?</b></summary>

Будут изменены все строки таблицы, если операция
успешно выполнится.

Поэтому необходимо внимательно проверять
условия UPDATE и DELETE.

</details>

<details>
<summary><b>17. Для чего используется DEFAULT?</b></summary>

Устанавливает значение по умолчанию,
если при добавлении записи значение не указано.

```sql
stock INTEGER DEFAULT 0
```

</details>

<details>
<summary><b>18. Что такое IDENTITY в PostgreSQL?</b></summary>

Механизм автоматической генерации значений
столбца с использованием последовательности.

```sql
id BIGINT GENERATED ALWAYS AS IDENTITY
```

Часто используется вместе с PRIMARY KEY.

</details>

<details>
<summary><b>19. Что делает оператор BETWEEN?</b></summary>

Проверяет принадлежность значения указанному
диапазону, включая обе границы.

```sql
WHERE price BETWEEN 100 AND 500
```

</details>

<details>
<summary><b>20. Зачем хранить unit_price в order_items?</b></summary>

Для сохранения стоимости товара на момент покупки.

Изменение текущей цены товара не должно изменять
стоимость ранее оформленного заказа.

</details>

## Практическая часть

Проектирование базы данных Online Store:

- categories
- products
- users
- orders
- order_items

Реализация CRUD-операций, фильтрации, поиска,
сортировки и пагинации.

## Вывод

В рамках занятия рассматриваются основы SQL,
проектирование реляционной базы данных и обеспечение
целостности данных с помощью ограничений PostgreSQL.