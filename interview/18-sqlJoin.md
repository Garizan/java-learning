# Урок №18. SQL JOIN

[Вернуться к содержанию](../README.md)

## Цель занятия

Изучение способов объединения реляционных таблиц,
связей между сущностями и получения данных
из нескольких таблиц одним SQL-запросом.

## Изученные темы

- INNER JOIN
- LEFT JOIN
- RIGHT JOIN
- FULL OUTER JOIN
- CROSS JOIN
- SELF JOIN
- Multiple JOIN
- Table Aliases
- ON и WHERE
- One-to-One
- One-to-Many
- Many-to-Many

## Виды JOIN

| JOIN | Назначение |
|---|---|
| INNER JOIN | Только совпадающие записи |
| LEFT JOIN | Все записи левой таблицы |
| RIGHT JOIN | Все записи правой таблицы |
| FULL OUTER JOIN | Все записи обеих таблиц |
| CROSS JOIN | Все возможные комбинации |
| SELF JOIN | Объединение таблицы с самой собой |

## Примеры SQL-запросов

### INNER JOIN

```sql
SELECT
    p.name AS product_name,
    c.name AS category_name
FROM products p
INNER JOIN categories c
    ON p.category_id = c.id;
```

### LEFT JOIN

```sql
SELECT
    c.name AS category_name,
    p.name AS product_name
FROM categories c
LEFT JOIN products p
    ON c.id = p.category_id;
```

### Поиск категорий без товаров

```sql
SELECT c.id, c.name
FROM categories c
LEFT JOIN products p
    ON c.id = p.category_id
WHERE p.id IS NULL;
```

### Объединение нескольких таблиц

```sql
SELECT
    o.id AS order_id,
    u.name AS customer,
    p.name AS product,
    oi.quantity,
    oi.unit_price,
    oi.quantity * oi.unit_price AS total
FROM orders o
JOIN users u
    ON o.user_id = u.id
JOIN order_items oi
    ON o.id = oi.order_id
JOIN products p
    ON oi.product_id = p.id;
```

## Связи между таблицами

| Связь | Пример | JPA |
|---|---|---|
| One-to-One | User — Profile | @OneToOne |
| One-to-Many | Category — Products | @OneToMany |
| Many-to-One | Product — Category | @ManyToOne |
| Many-to-Many | Orders — Products | @ManyToMany |

---

## Возможные вопросы на собеседовании

<details>
<summary><b>1. Что такое JOIN в SQL?</b></summary>

JOIN — операция объединения строк двух или нескольких
таблиц на основании заданного условия.

</details>

<details>
<summary><b>2. Чем INNER JOIN отличается от LEFT JOIN?</b></summary>

INNER JOIN возвращает только совпадающие записи.

LEFT JOIN возвращает все записи левой таблицы,
даже если в правой таблице отсутствуют совпадения.

При отсутствии совпадений поля правой таблицы
будут содержать NULL.

</details>

<details>
<summary><b>3. Что такое OUTER JOIN?</b></summary>

Объединение, которое сохраняет несовпадающие
строки одной или обеих таблиц.

К OUTER JOIN относятся:

- LEFT JOIN
- RIGHT JOIN
- FULL OUTER JOIN

</details>

<details>
<summary><b>4. Можно ли заменить RIGHT JOIN на LEFT JOIN?</b></summary>

Да. Достаточно поменять таблицы местами
и сохранить соответствующее условие объединения.

</details>

<details>
<summary><b>5. Что такое FULL OUTER JOIN?</b></summary>

Возвращает совпадающие записи и несовпадающие
записи обеих таблиц.

При отсутствии соответствия используются NULL.

</details>

<details>
<summary><b>6. Что такое CROSS JOIN?</b></summary>

Декартово произведение двух таблиц.

Каждая строка первой таблицы объединяется
с каждой строкой второй таблицы.

Если первая таблица содержит 10 записей,
а вторая — 5, результат будет содержать 50 записей.

</details>

<details>
<summary><b>7. Что такое SELF JOIN?</b></summary>

Объединение таблицы с самой собой.

Например, для получения имени сотрудника
и имени его руководителя.

```sql
SELECT
    e.name AS employee,
    m.name AS manager
FROM employees e
LEFT JOIN employees m
    ON e.manager_id = m.id;
```

</details>

<details>
<summary><b>8. Чем ON отличается от WHERE?</b></summary>

ON определяет соответствие строк при объединении.

WHERE фильтрует результат объединения.

При использовании LEFT JOIN условие в WHERE
может удалить строки, которые не имеют совпадений.

</details>

<details>
<summary><b>9. Как найти пользователей, у которых нет заказов?</b></summary>

Использовать LEFT JOIN и проверить,
что идентификатор заказа равен NULL.

```sql
SELECT u.*
FROM users u
LEFT JOIN orders o
    ON u.id = o.user_id
WHERE o.id IS NULL;
```

</details>

<details>
<summary><b>10. Можно ли объединить больше двух таблиц?</b></summary>

Да. SQL позволяет использовать несколько JOIN
в одном запросе.

```sql
SELECT *
FROM orders o
JOIN users u ON o.user_id = u.id
JOIN order_items oi ON o.id = oi.order_id;
```

</details>

<details>
<summary><b>11. Может ли JOIN вернуть больше записей, чем исходная таблица?</b></summary>

Да.

Если одной записи первой таблицы соответствует
несколько записей второй таблицы, первая запись
будет представлена в результате несколько раз.

Например, категория с пятью товарами даст пять строк.

</details>

<details>
<summary><b>12. Как реализуется связь Many-to-Many?</b></summary>

Через промежуточную таблицу, содержащую внешние
ключи на обе связанные таблицы.

Например:

orders — order_items — products.

</details>

<details>
<summary><b>13. Обязательно ли иметь FOREIGN KEY для выполнения JOIN?</b></summary>

Нет.

JOIN может использовать любое допустимое
условие объединения.

FOREIGN KEY необходим для обеспечения
ссылочной целостности данных.

</details>

<details>
<summary><b>14. Что такое Hash Join?</b></summary>

Алгоритм объединения таблиц, использующий
хеш-таблицу для поиска соответствующих записей.

</details>

<details>
<summary><b>15. Для чего используются псевдонимы таблиц?</b></summary>

Для сокращения SQL-запросов, устранения
неоднозначности имён столбцов и выполнения SELF JOIN.

```sql
SELECT p.name
FROM products AS p;
```

</details>

<details>
<summary><b>16. Чем One-to-Many отличается от Many-to-One?</b></summary>

Это два направления одной связи.

One-to-Many: одна категория содержит много товаров.

Many-to-One: много товаров принадлежат одной категории.

</details>

<details>
<summary><b>17. Как реализовать связь One-to-One?</b></summary>

Добавить внешний ключ с ограничением UNIQUE.

Например, таблица профилей содержит уникальный
user_id, который ссылается на таблицу пользователей.

</details>

<details>
<summary><b>18. Что такое Nested Loop Join?</b></summary>

Алгоритм объединения, при котором для строк
одного источника выполняется поиск соответствующих
строк другого источника.

Без подходящих индексов может быть дорогим
для больших наборов данных.

</details>

<details>
<summary><b>19. Что такое Merge Join?</b></summary>

Алгоритм объединения, который обрабатывает два
источника, упорядоченных по ключу объединения,
и последовательно находит совпадения.

</details>

<details>
<summary><b>20. Как PostgreSQL выбирает алгоритм JOIN?</b></summary>

Планировщик запросов анализирует статистику,
размеры таблиц, индексы и предполагаемую стоимость
выполнения различных планов.

После этого выбирается подходящий план выполнения.

Для анализа можно использовать EXPLAIN.

```sql
EXPLAIN
SELECT *
FROM products p
JOIN categories c
    ON p.category_id = c.id;
```

</details>

## Практическая часть

- Получение товаров с названиями категорий.
- Поиск пользователей без заказов.
- Поиск категорий без товаров.
- Поиск товаров без продаж.
- Получение подробной информации о заказах.
- Объединение нескольких таблиц.
- Подготовка запросов для будущего Repository.

## Вывод

В рамках занятия рассматриваются основные виды JOIN,
связи реляционных таблиц и получение информации
из нескольких таблиц. Эти знания необходимы для
дальнейшего изучения JDBC, Hibernate и Spring Data JPA.