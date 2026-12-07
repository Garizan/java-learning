# Collections Framework

[Вернуться к содержанию](../README.md)

## 1. Что такое Java Collections Framework?

<details>
<summary>Показать ответ</summary>

Набор интерфейсов, классов и алгоритмов
для хранения и обработки групп объектов.

</details>

## 2. Какие основные интерфейсы существуют?

<details>
<summary>Показать ответ</summary>

- Collection
- List
- Set
- Queue
- Deque
- Map

Map не наследуется от Collection.

</details>

## 3. Чем отличаются List, Set и Map?

<details>
<summary>Показать ответ</summary>

- List — упорядоченная последовательность элементов.
- Set — набор уникальных элементов.
- Map — пары ключ-значение с уникальными ключами.

</details>

## 4. Что такое ArrayList?

<details>
<summary>Показать ответ</summary>

Реализация List на основе динамического массива.

```java
List<String> names = new ArrayList<>();
```

</details>

## 5. Что такое LinkedList?

<details>
<summary>Показать ответ</summary>

Реализация List и Deque
на основе двусвязного списка.

</details>

## 6. Чем отличаются ArrayList и LinkedList?

<details>
<summary>Показать ответ</summary>

| Операция | ArrayList | LinkedList |
|----------|-----------|------------|
| Доступ по индексу | O(1) | O(n) |
| Добавление в конец | O(1) амортизированно | O(1) |
| Добавление в начало | O(n) | O(1) |
| Поиск элемента | O(n) | O(n) |
| Удаление по индексу | O(n) | O(n) |

</details>

## 7. Когда использовать ArrayList?

<details>
<summary>Показать ответ</summary>

Когда нужен быстрый доступ по индексу
и преимущественно добавление элементов в конец.

В большинстве обычных задач ArrayList —
хороший первоначальный выбор.

</details>

## 8. Когда использовать LinkedList?

<details>
<summary>Показать ответ</summary>

Когда необходимы операции связанного списка
или частые изменения через уже найденный узел
с помощью итератора.

Для обычной очереди часто лучше использовать ArrayDeque.

</details>

## 9. Что такое capacity в ArrayList?

<details>
<summary>Показать ответ</summary>

Размер внутреннего массива,
который может быть больше количества элементов.

</details>

## 10. Чем size отличается от capacity?

<details>
<summary>Показать ответ</summary>

size — количество элементов.

capacity — вместимость внутреннего массива.

</details>

## 11. Как увеличивается ArrayList?

<details>
<summary>Показать ответ</summary>

При нехватке места создаётся внутренний массив
большего размера, в который копируются элементы.

В современных реализациях OpenJDK рост обычно
составляет примерно 1,5 раза.

Точный коэффициент не гарантируется спецификацией.

</details>

## 12. Что такое HashSet?

<details>
<summary>Показать ответ</summary>

Реализация Set, основанная на хешировании.

Не допускает дубликатов и не гарантирует порядок.

</details>

## 13. Как HashSet определяет уникальность объектов?

<details>
<summary>Показать ответ</summary>

Использует hashCode() и equals().

</details>

## 14. Может ли HashSet содержать null?

<details>
<summary>Показать ответ</summary>

Да, один элемент null.

</details>

## 15. Что такое LinkedHashSet?

<details>
<summary>Показать ответ</summary>

Реализация Set, сохраняющая порядок добавления элементов.

</details>

## 16. Что такое TreeSet?

<details>
<summary>Показать ответ</summary>

Реализация NavigableSet,
хранящая элементы в отсортированном порядке.

</details>

## 17. Чем отличаются HashSet и TreeSet?

<details>
<summary>Показать ответ</summary>

**HashSet:**

- Не гарантирует порядок.
- Основные операции обычно O(1).

**TreeSet:**

- Хранит элементы отсортированными.
- Основные операции O(log n).

</details>

## 18. Что такое HashMap?

<details>
<summary>Показать ответ</summary>

Реализация Map, основанная на хеш-таблице.

```java
Map<Long, String> products = new HashMap<>();

products.put(1L, "Laptop");
products.put(2L, "Phone");
```

</details>

## 19. Как работает HashMap?

<details>
<summary>Показать ответ</summary>

1. Вычисляет хеш ключа.
2. Определяет соответствующий bucket.
3. Проверяет ключи на равенство.
4. Сохраняет или возвращает значение.

</details>

## 20. Что такое bucket?

<details>
<summary>Показать ответ</summary>

Область внутренней хеш-таблицы,
в которой могут храниться одна или несколько записей.

</details>

## 21. Что такое коллизия в HashMap?

<details>
<summary>Показать ответ</summary>

Ситуация, когда разные ключи
попадают в одну область хранения.

</details>

## 22. Как HashMap обрабатывает коллизии?

<details>
<summary>Показать ответ</summary>

Хранит несколько записей в одном bucket.

В современных реализациях Java при определённых
условиях список записей преобразуется в дерево.

</details>

## 23. Какова сложность операций HashMap?

<details>
<summary>Показать ответ</summary>

get() и put() обычно выполняются за O(1)
при хорошем распределении хешей.

При неблагоприятных условиях сложность ухудшается.

</details>

## 24. Что такое Load Factor?

<details>
<summary>Показать ответ</summary>

Коэффициент заполнения хеш-таблицы.

Стандартное значение HashMap — 0.75.

</details>

## 25. Что такое Rehashing?

<details>
<summary>Показать ответ</summary>

Перераспределение записей при изменении
размера внутренней хеш-таблицы.

</details>

## 26. Может ли HashMap содержать null?

<details>
<summary>Показать ответ</summary>

Да. Один null-ключ и несколько null-значений.

</details>

## 27. Что произойдёт при добавлении существующего ключа?

<details>
<summary>Показать ответ</summary>

Старое значение будет заменено новым.

```java
map.put(1, "Java");
map.put(1, "Python");
```

Ключ 1 будет связан со значением Python.

</details>

## 28. Что возвращает get(), если ключ отсутствует?

<details>
<summary>Показать ответ</summary>

null.

Чтобы отличить отсутствующий ключ
от ключа со значением null,
можно использовать containsKey().

</details>

## 29. Чем отличается containsKey() от containsValue()?

<details>
<summary>Показать ответ</summary>

containsKey() проверяет наличие ключа.

containsValue() проверяет наличие значения.

</details>

## 30. Что такое LinkedHashMap?

<details>
<summary>Показать ответ</summary>

Реализация Map, поддерживающая предсказуемый
порядок обхода.

По умолчанию сохраняет порядок вставки.

</details>

## 31. Что такое TreeMap?

<details>
<summary>Показать ответ</summary>

Реализация NavigableMap,
хранящая ключи в отсортированном порядке.

Основные операции выполняются за O(log n).

</details>

## 32. Чем HashMap отличается от Hashtable?

<details>
<summary>Показать ответ</summary>

**HashMap:**

- Не синхронизирован.
- Допускает null-ключ и null-значения.

**Hashtable:**

- Синхронизирует основные методы.
- Не допускает null.
- Является устаревшей реализацией.

</details>

## 33. Что такое ConcurrentHashMap?

<details>
<summary>Показать ответ</summary>

Потокобезопасная реализация Map,
предназначенная для конкурентного доступа.

Не допускает null-ключи и null-значения.

</details>

## 34. Что такое Iterator?

<details>
<summary>Показать ответ</summary>

Объект для последовательного обхода коллекции.

```java
Iterator<String> iterator = names.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

</details>

## 35. Какие основные методы имеет Iterator?

<details>
<summary>Показать ответ</summary>

- hasNext()
- next()
- remove()
- forEachRemaining()

</details>

## 36. Чем Iterator отличается от ListIterator?

<details>
<summary>Показать ответ</summary>

Iterator поддерживает последовательный обход.

ListIterator позволяет обходить список в обе стороны,
а также добавлять и заменять элементы.

</details>

## 37. Что такое ConcurrentModificationException?

<details>
<summary>Показать ответ</summary>

Исключение, которое может возникнуть
при обнаружении недопустимого изменения коллекции
во время её обхода.

</details>

## 38. Как безопасно удалить элемент при обходе коллекции?

<details>
<summary>Показать ответ</summary>

Для поддерживающих эту операцию итераторов
используется iterator.remove().

```java
Iterator<String> iterator = names.iterator();

while (iterator.hasNext()) {
    if (iterator.next().equals("Java")) {
        iterator.remove();
    }
}
```

</details>

## 39. Чем Collection отличается от Collections?

<details>
<summary>Показать ответ</summary>

Collection — интерфейс.

Collections — вспомогательный класс
со статическими методами.

</details>

## 40. Как отсортировать список?

<details>
<summary>Показать ответ</summary>

```java
Collections.sort(numbers);
```

Также можно использовать:

```java
numbers.sort(Comparator.naturalOrder());
```

</details>

## 41. Как перебрать HashMap?

<details>
<summary>Показать ответ</summary>

```java
for (Map.Entry<Long, String> entry : products.entrySet()) {
    System.out.println(entry.getKey());
    System.out.println(entry.getValue());
}
```

</details>

## 42. Чем отличаются keySet(), values() и entrySet()?

<details>
<summary>Показать ответ</summary>

- keySet() — представление ключей.
- values() — представление значений.
- entrySet() — представление пар ключ-значение.

</details>

## 43. Как удалить число из List<Integer>?

<details>
<summary>Показать ответ</summary>

```java
numbers.remove(Integer.valueOf(10));
```

Вызов remove(10) попытается удалить элемент
с индексом 10.

</details>

## 44. Как удалить дубликаты из списка?

<details>
<summary>Показать ответ</summary>

```java
Set<String> unique = new HashSet<>(names);
```

Для сохранения порядка добавления:

```java
Set<String> unique = new LinkedHashSet<>(names);
```

</details>

## 45. Чем отличаются List.of() и ArrayList?

<details>
<summary>Показать ответ</summary>

List.of() создаёт немодифицируемый список
и не допускает null.

ArrayList является изменяемой коллекцией
и допускает null.

</details>

## 46. Что такое Big O?

<details>
<summary>Показать ответ</summary>

Асимптотическая оценка роста сложности алгоритма
относительно размера входных данных.

</details>

## 47. Какие основные сложности существуют?

<details>
<summary>Показать ответ</summary>

| Сложность | Название |
|-----------|----------|
| O(1) | Постоянная |
| O(log n) | Логарифмическая |
| O(n) | Линейная |
| O(n log n) | Линейно-логарифмическая |
| O(n²) | Квадратичная |
| O(2^n) | Экспоненциальная |

</details>

## 48. Как выбрать подходящую коллекцию?

<details>
<summary>Показать ответ</summary>

- Доступ по индексу — ArrayList.
- Уникальные элементы — HashSet.
- Уникальные элементы с порядком — LinkedHashSet.
- Отсортированные элементы — TreeSet.
- Поиск по ключу — HashMap.
- Отсортированные ключи — TreeMap.
- Очередь или стек — ArrayDeque.

</details>