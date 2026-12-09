# SQL Subqueries и CTE

[Вернуться к содержанию](../README.md)

## 1. Что такое Subquery?

<details>
<summary>Показать ответ</summary>

SQL-запрос, вложенный в другой SQL-запрос.

```sql
SELECT *
FROM products
WHERE price > (
    SELECT AVG(price)
    FROM products
);
```

</details>

## 2. Где можно использовать подзапросы?

<details>
<summary>Показать ответ</summary>

- SELECT
- FROM
- WHERE
- HAVING

Также в других допустимых конструкциях SQL.

</details>

## 3. Что такое скалярный подзапрос?

<details>
<summary>Показать ответ</summary>

Подзапрос, возвращающий один столбец
и не более одной строки.

Если строк нет, результат равен NULL.

Если строк несколько, возникает ошибка.

</details>

## 4. Чем IN отличается от EXISTS?

<details>
<summary>Показать ответ</summary>

IN проверяет принадлежность значения набору.

EXISTS проверяет наличие хотя бы одной строки
в результате подзапроса.

```sql
SELECT *
FROM users u
WHERE EXISTS (
    SELECT 1
    FROM orders o
    WHERE o.user_id = u.id
);
```

</details>

## 5. В чём проблема NOT IN и NULL?

<details>
<summary>Показать ответ</summary>

При наличии NULL внутри набора NOT IN может
возвращать UNKNOWN вместо TRUE.

```sql
SELECT 5 NOT IN (1, 2, NULL);
```

Результат: NULL.

Для проверки отсутствия связанных записей
часто удобнее использовать NOT EXISTS.

</details>

## 6. Что такое коррелированный подзапрос?

<details>
<summary>Показать ответ</summary>

Подзапрос, использующий значения
из внешнего запроса.

```sql
SELECT *
FROM products p
WHERE price > (
    SELECT AVG(p2.price)
    FROM products p2
    WHERE p2.category_id = p.category_id
);
```

</details>

## 7. Почему внутри EXISTS используется SELECT 1?

<details>
<summary>Показать ответ</summary>

EXISTS проверяет наличие строк,
а не содержимое возвращаемых столбцов.

SELECT 1 подчёркивает, что сами данные
внутреннего запроса не нужны.

</details>

## 8. Что такое CTE?

<details>
<summary>Показать ответ</summary>

Common Table Expression — именованный
промежуточный результат SQL-запроса.

Создаётся с помощью WITH.

```sql
WITH expensive_products AS (
    SELECT *
    FROM products
    WHERE price > 500
)
SELECT *
FROM expensive_products;
```

</details>

## 9. Чем CTE отличается от подзапроса?

<details>
<summary>Показать ответ</summary>

CTE имеет имя и позволяет разделить
сложный запрос на логические этапы.

К одному CTE можно обращаться несколько раз
в пределах одного SQL-оператора.

</details>

## 10. Является ли CTE временной таблицей?

<details>
<summary>Показать ответ</summary>

Нет.

CTE существует в пределах одного SQL-оператора.

Временная таблица является отдельным объектом
базы данных.

</details>

## 11. Всегда ли CTE быстрее подзапроса?

<details>
<summary>Показать ответ</summary>

Нет.

Производительность зависит от плана выполнения,
индексов, статистики и структуры запроса.

Для анализа используется EXPLAIN ANALYZE.

</details>

## 12. Можно ли использовать несколько CTE?

<details>
<summary>Показать ответ</summary>

Да.

```sql
WITH order_totals AS (
    SELECT
        order_id,
        SUM(quantity * unit_price) AS total
    FROM order_items
    GROUP BY order_id
),
average_order AS (
    SELECT AVG(total) AS average_total
    FROM order_totals
)
SELECT *
FROM average_order;
```

CTE перечисляются через запятую.

</details>

## 13. Чем ANY отличается от ALL?

<details>
<summary>Показать ответ</summary>

ANY — условие должно выполняться хотя бы
для одного значения.

ALL — условие должно выполняться
для всех значений.

```sql
SELECT 50 > ANY (ARRAY[30, 80]);
-- true

SELECT 50 > ALL (ARRAY[30, 80]);
-- false
```

</details>

## 14. Как найти пользователей без заказов?

<details>
<summary>Показать ответ</summary>

Использовать NOT EXISTS.

```sql
SELECT *
FROM users u
WHERE NOT EXISTS (
    SELECT 1
    FROM orders o
    WHERE o.user_id = u.id
);
```

Также можно использовать LEFT JOIN
и проверку orders.id IS NULL.

</details>

## 15. Как найти все товары с максимальной ценой?

<details>
<summary>Показать ответ</summary>

```sql
SELECT *
FROM products
WHERE price = (
    SELECT MAX(price)
    FROM products
);
```

Запрос вернёт все товары с максимальной ценой,
даже если таких товаров несколько.

</details>

## 16. Что такое рекурсивный CTE?

<details>
<summary>Показать ответ</summary>

CTE, который обращается к собственному результату.

Объявляется через WITH RECURSIVE.

Используется для обработки:

- Деревьев категорий.
- Иерархий сотрудников.
- Вложенных структур.
- Рекурсивных последовательностей.

</details>
