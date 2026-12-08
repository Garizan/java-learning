# SQL Aggregation — GROUP BY и HAVING

[Вернуться к содержанию](../README.md)

## 1. Что такое агрегатная функция?

<details>
<summary>Показать ответ</summary>

Функция, которая обрабатывает множество строк
и возвращает одно итоговое значение для каждой группы.

Основные функции:

- COUNT()
- SUM()
- AVG()
- MIN()
- MAX()

</details>

## 2. Чем COUNT(*) отличается от COUNT(column)?

<details>
<summary>Показать ответ</summary>

COUNT(*) подсчитывает все строки.

COUNT(column) подсчитывает только строки,
в которых значение столбца не равно NULL.

</details>

## 3. Для чего используется GROUP BY?

<details>
<summary>Показать ответ</summary>

Для группировки строк по одному или нескольким
столбцам.

```sql
SELECT category_id, COUNT(*)
FROM products
GROUP BY category_id;
```

</details>

## 4. Чем WHERE отличается от HAVING?

<details>
<summary>Показать ответ</summary>

WHERE фильтрует строки до группировки.

HAVING фильтрует группы после GROUP BY.

```sql
SELECT category_id, COUNT(*)
FROM products
WHERE stock > 0
GROUP BY category_id
HAVING COUNT(*) >= 2;
```

</details>

## 5. Можно ли использовать COUNT() в WHERE?

<details>
<summary>Показать ответ</summary>

Нельзя напрямую использовать агрегат текущего
уровня запроса в WHERE.

Для фильтрации групп используется HAVING.

Агрегаты также можно использовать в отдельных
подзапросах.

</details>

## 6. Как AVG() обрабатывает NULL?

<details>
<summary>Показать ответ</summary>

AVG() игнорирует NULL.

Среднее для значений 10, 20 и NULL равно 15.

</details>

## 7. Что возвращает SUM() при отсутствии строк?

<details>
<summary>Показать ответ</summary>

NULL.

Для получения нуля используется COALESCE.

```sql
SELECT COALESCE(SUM(price), 0)
FROM products;
```

</details>

## 8. Что возвращает COUNT() при отсутствии строк?

<details>
<summary>Показать ответ</summary>

0.

</details>

## 9. Для чего используется DISTINCT?

<details>
<summary>Показать ответ</summary>

Для исключения повторяющихся строк результата.

```sql
SELECT DISTINCT category_id
FROM products;
```

COUNT(DISTINCT column) подсчитывает уникальные
ненулевые значения столбца.

</details>

## 10. Почему COUNT(*) после LEFT JOIN может вернуть 1 для пустой категории?

<details>
<summary>Показать ответ</summary>

LEFT JOIN сохраняет строку левой таблицы
при отсутствии соответствующей записи.

COUNT(*) учитывает эту строку.

Для подсчёта связанных товаров следует
использовать COUNT(p.id).

```sql
SELECT c.name, COUNT(p.id)
FROM categories c
LEFT JOIN products p
    ON c.id = p.category_id
GROUP BY c.id, c.name;
```

</details>

## 11. Можно ли группировать по нескольким столбцам?

<details>
<summary>Показать ответ</summary>

Да.

```sql
GROUP BY category_id, status
```

Группы формируются для каждой комбинации значений.

</details>

## 12. Что такое COALESCE?

<details>
<summary>Показать ответ</summary>

Функция, возвращающая первое значение,
которое не равно NULL.

```sql
SELECT COALESCE(NULL, 100);
```

Результат: 100.

</details>

## 13. Чем SUM(price) отличается от SUM(price * quantity)?

<details>
<summary>Показать ответ</summary>

SUM(price) вычисляет сумму цен.

SUM(price * quantity) вычисляет общую стоимость
с учётом количества единиц.

</details>

## 14. Для чего используется CASE WHEN?

<details>
<summary>Показать ответ</summary>

Для условных вычислений в SQL.

```sql
SELECT
    SUM(
        CASE
            WHEN stock > 0 THEN 1
            ELSE 0
        END
    )
FROM products;
```

</details>

## 15. Что такое FILTER?

<details>
<summary>Показать ответ</summary>

Позволяет фильтровать строки для конкретной
агрегатной функции.

```sql
SELECT
    COUNT(*) FILTER (WHERE stock > 0)
FROM products;
```

</details>

## 16. Каков логический порядок выполнения SQL-запроса?

<details>
<summary>Показать ответ</summary>

1. FROM / JOIN
2. WHERE
3. GROUP BY
4. HAVING
5. SELECT
6. DISTINCT
7. ORDER BY
8. LIMIT / OFFSET

Физический план выполнения может отличаться.

</details>

## 17. Можно ли использовать HAVING без GROUP BY?

<details>
<summary>Показать ответ</summary>

Да. Все подходящие строки рассматриваются
как одна группа.

```sql
SELECT COUNT(*)
FROM products
HAVING COUNT(*) > 5;
```

</details>

## 18. Почему агрегирование лучше выполнять в базе данных?

<details>
<summary>Показать ответ</summary>

База данных может выполнить вычисления
без передачи всех записей в Java-приложение.

Это часто уменьшает сетевой трафик,
потребление оперативной памяти и нагрузку
на backend.

</details>
