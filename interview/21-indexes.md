# SQL Indexes и Query Optimization

[Вернуться к содержанию](../README.md)

## 1. Что такое индекс базы данных?

<details>
<summary>Показать ответ</summary>

Дополнительная структура данных,
которая ускоряет поиск записей в таблице.

```sql
CREATE INDEX idx_products_name
ON products(name);
```

</details>

## 2. Какой тип индекса используется по умолчанию в PostgreSQL?

<details>
<summary>Показать ответ</summary>

B-Tree.

Поддерживает поиск по равенству,
диапазонам и сортировку.

</details>

## 3. Что такое B-Tree?

<details>
<summary>Показать ответ</summary>

Сбалансированная древовидная структура данных,
которая обеспечивает эффективный поиск значений.

</details>

## 4. Чем B-Tree отличается от Hash Index?

<details>
<summary>Показать ответ</summary>

B-Tree поддерживает:

- Поиск по равенству.
- Поиск по диапазону.
- Сортировку.

Hash Index поддерживает поиск по равенству.

```sql
CREATE INDEX idx_products_name_hash
ON products USING HASH(name);
```

</details>

## 5. Какие недостатки имеют индексы?

<details>
<summary>Показать ответ</summary>

- Занимают дополнительное место на диске.
- Могут замедлять INSERT, UPDATE и DELETE.
- Требуют обслуживания при изменении данных.

</details>

## 6. Создаётся ли индекс автоматически для PRIMARY KEY?

<details>
<summary>Показать ответ</summary>

Да.

PostgreSQL автоматически создаёт
уникальный индекс для первичного ключа.

</details>

## 7. Создаётся ли индекс автоматически для FOREIGN KEY?

<details>
<summary>Показать ответ</summary>

Нет.

На ссылающемся столбце внешний ключ
не создаёт индекс автоматически.

При необходимости индекс создаётся вручную.

```sql
CREATE INDEX idx_products_category
ON products(category_id);
```

</details>

## 8. Что такое составной индекс?

<details>
<summary>Показать ответ</summary>

Индекс, созданный по нескольким столбцам.

```sql
CREATE INDEX idx_products_category_price
ON products(category_id, price);
```

</details>

## 9. Имеет ли значение порядок столбцов составного индекса?

<details>
<summary>Показать ответ</summary>

Да.

Индексы (category_id, price)
и (price, category_id) не являются
полностью взаимозаменяемыми.

Порядок столбцов влияет на эффективность
поиска и сортировки.

</details>

## 10. Что такое уникальный индекс?

<details>
<summary>Показать ответ</summary>

Индекс, обеспечивающий уникальность значений
с учётом правил обработки NULL.

```sql
CREATE UNIQUE INDEX idx_users_email
ON users(email);
```

Ограничение UNIQUE в PostgreSQL также
автоматически создаёт уникальный индекс.

</details>

## 11. Что такое частичный индекс?

<details>
<summary>Показать ответ</summary>

Индекс, содержащий только строки,
которые удовлетворяют заданному условию.

```sql
CREATE INDEX idx_available_products
ON products(price)
WHERE stock > 0;
```

</details>

## 12. Что такое Sequential Scan?

<details>
<summary>Показать ответ</summary>

Последовательное чтение таблицы.

Может быть эффективнее индекса,
если таблица маленькая или запрос
возвращает большую часть записей.

</details>

## 13. Что такое Index Scan?

<details>
<summary>Показать ответ</summary>

Поиск записей с помощью индекса
с последующим обращением к данным таблицы.

</details>

## 14. Что такое Index Only Scan?

<details>
<summary>Показать ответ</summary>

Способ выполнения запроса,
при котором необходимые значения
получаются непосредственно из индекса.

Обращения к таблице могут потребоваться
для проверки видимости строк.

</details>

## 15. Чем EXPLAIN отличается от EXPLAIN ANALYZE?

<details>
<summary>Показать ответ</summary>

EXPLAIN показывает предполагаемый план.

EXPLAIN ANALYZE выполняет запрос
и показывает фактические показатели.

```sql
EXPLAIN (ANALYZE, BUFFERS)
SELECT *
FROM products
WHERE name = 'Laptop';
```

</details>

## 16. Почему PostgreSQL может не использовать индекс?

<details>
<summary>Показать ответ</summary>

Возможные причины:

- Маленькая таблица.
- Запрос возвращает много строк.
- Неподходящий индекс.
- Неактуальная статистика.
- Последовательное чтение дешевле.

</details>

## 17. Можно ли создать индекс по выражению?

<details>
<summary>Показать ответ</summary>

Да.

```sql
CREATE INDEX idx_users_lower_email
ON users(LOWER(email));
```

Подходит для запросов с соответствующим
выражением LOWER(email).

</details>

## 18. Стоит ли создавать индексы для всех столбцов?

<details>
<summary>Показать ответ</summary>

Нет.

Индексы увеличивают размер базы данных
и могут замедлять операции записи.

Индексация должна основываться
на реальных запросах приложения.

</details>

## 19. Для чего используется ANALYZE?

<details>
<summary>Показать ответ</summary>

Для сбора статистики о данных таблицы.

Оптимизатор использует эту статистику
для выбора плана выполнения.

```sql
ANALYZE products;
```

</details>

## 20. Как ускорить поиск по подстроке в PostgreSQL?

<details>
<summary>Показать ответ</summary>

Можно использовать расширение pg_trgm
и GIN-индекс.

```sql
CREATE EXTENSION IF NOT EXISTS pg_trgm;

CREATE INDEX idx_products_name_trgm
ON products USING GIN(name gin_trgm_ops);
```

Пример запроса:

```sql
SELECT *
FROM products
WHERE name ILIKE '%laptop%';
```

</details>
