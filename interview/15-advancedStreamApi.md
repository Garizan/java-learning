# Урок №15. Advanced Stream API и Optional

[Вернуться к содержанию](../README.md)

## Цель занятия

Изучение продвинутых возможностей Stream API,
работы с Optional, группировки данных и выполнения
денежных вычислений с помощью BigDecimal.

## Изученные темы

- reduce()
- flatMap()
- Collectors.groupingBy()
- Collectors.partitioningBy()
- anyMatch(), allMatch(), noneMatch()
- findFirst(), findAny()
- Optional
- BigDecimal
- parallelStream()

## Основные методы

| Метод | Назначение |
|---|---|
| reduce() | Объединение элементов в один результат |
| flatMap() | Объединение вложенных потоков |
| groupingBy() | Группировка элементов по ключу |
| partitioningBy() | Разделение элементов по условию |
| anyMatch() | Проверка хотя бы одного элемента |
| allMatch() | Проверка всех элементов |
| noneMatch() | Проверка отсутствия совпадений |
| findFirst() | Получение первого элемента |
| findAny() | Получение любого элемента |
| orElse() | Возвращение запасного значения |
| orElseGet() | Ленивое получение запасного значения |
| orElseThrow() | Генерация исключения |

## Примеры кода

### Суммирование элементов

```java
int sum = numbers.stream()
        .reduce(0, Integer::sum);
```

### Группировка товаров

```java
Map<String, List<Product>> result = products.stream()
        .collect(Collectors.groupingBy(
                Product::getCategory
        ));
```

### Поиск товара

```java
Optional<Product> product = products.stream()
        .filter(p -> p.getId().equals(1L))
        .findFirst();
```

### Работа с BigDecimal

```java
BigDecimal a = new BigDecimal("0.1");
BigDecimal b = new BigDecimal("0.2");

System.out.println(a.add(b));
```

---

## Возможные вопросы на собеседовании

<details>
<summary><b>1. Чем map() отличается от flatMap()?</b></summary>

`map()` преобразует каждый элемент в другое значение.

`flatMap()` преобразует элементы в потоки и объединяет
их в один общий поток.

Например, Stream<List<Product>> преобразуется
в Stream<Product>.

</details>

<details>
<summary><b>2. Для чего используется reduce()?</b></summary>

Для объединения элементов потока в один результат:
сумму, произведение, максимум или минимум.

```java
int sum = numbers.stream()
        .reduce(0, Integer::sum);
```

</details>

<details>
<summary><b>3. Чем groupingBy() отличается от partitioningBy()?</b></summary>

`groupingBy()` группирует элементы по произвольному ключу.

`partitioningBy()` разделяет элементы на две группы:
true и false.

</details>

<details>
<summary><b>4. Что такое Optional?</b></summary>

Optional — контейнер, который может содержать
ненулевое значение или быть пустым.

Используется для явного представления отсутствующего
результата.

```java
Optional<String> name = Optional.of("Java");
```

</details>

<details>
<summary><b>5. Чем Optional.of() отличается от Optional.ofNullable()?</b></summary>

`Optional.of()` не допускает null и выбрасывает
NullPointerException.

`Optional.ofNullable()` при получении null
возвращает пустой Optional.

</details>

<details>
<summary><b>6. Чем orElse() отличается от orElseGet()?</b></summary>

Аргумент `orElse()` вычисляется заранее,
даже если Optional содержит значение.

`orElseGet()` принимает Supplier, который вызывается
только при отсутствии значения.

```java
optional.orElse(createDefault());

optional.orElseGet(() -> createDefault());
```

</details>

<details>
<summary><b>7. Что произойдёт при вызове get() у пустого Optional?</b></summary>

Будет выброшено исключение NoSuchElementException.

Лучше использовать orElse(), orElseGet(),
orElseThrow() или ifPresent().

</details>

<details>
<summary><b>8. Чем findFirst() отличается от findAny()?</b></summary>

findFirst() возвращает первый элемент с учётом
порядка потока, если он определён.

findAny() может вернуть любой элемент потока.

</details>

<details>
<summary><b>9. Всегда ли parallelStream() быстрее stream()?</b></summary>

Нет.

Параллельная обработка требует дополнительных
ресурсов для распределения и объединения работы.

Для небольших коллекций обычный Stream
может работать быстрее.

</details>

<details>
<summary><b>10. Почему для денежных значений используется BigDecimal?</b></summary>

BigDecimal позволяет выполнять точные десятичные
вычисления без типичных ошибок представления double.

```java
BigDecimal price = new BigDecimal("19.99");
```

</details>

<details>
<summary><b>11. Чем anyMatch(), allMatch() и noneMatch() отличаются?</b></summary>

- anyMatch() — хотя бы один элемент соответствует условию.
- allMatch() — все элементы соответствуют условию.
- noneMatch() — ни один элемент не соответствует условию.

</details>

<details>
<summary><b>12. Что возвращают Match-операции для пустого Stream?</b></summary>

| Метод | Результат |
|---|---|
| anyMatch() | false |
| allMatch() | true |
| noneMatch() | true |

</details>

<details>
<summary><b>13. Для чего используется orElseThrow()?</b></summary>

Для получения значения из Optional или генерации
исключения, если значение отсутствует.

```java
Product product = findById(id)
        .orElseThrow(() ->
                new RuntimeException("Product not found"));
```

</details>

<details>
<summary><b>14. Является ли BigDecimal изменяемым объектом?</b></summary>

Нет. BigDecimal является immutable.

Каждая математическая операция возвращает новый объект.

```java
price = price.add(new BigDecimal("10"));
```

</details>

<details>
<summary><b>15. Можно ли изменять ArrayList внутри parallelStream()?</b></summary>

Несинхронизированное добавление элементов в общий
ArrayList из нескольких потоков небезопасно.

Лучше использовать collect() или toList().

</details>

## Практическая часть

- Суммирование элементов через reduce().
- Обработка вложенных коллекций через flatMap().
- Группировка товаров по категориям.
- Подсчёт количества товаров на складе.
- Поиск товаров с помощью Optional.
- Разработка ProductService.
- Использование ProductNotFoundException.

## Вывод

В рамках занятия рассматриваются продвинутые возможности
Stream API, обработка отсутствующих значений и выполнение
точных денежных вычислений. Полученные знания применимы
при разработке сервисного слоя Spring Boot.