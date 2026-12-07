# Generics — вопросы на собеседовании

[Вернуться к содержанию](../README.md)

## 1. Что такое Generics?

<details>
<summary>Показать ответ</summary>

Механизм параметризации типов,
позволяющий создавать универсальные классы,
интерфейсы и методы.

</details>

## 2. Зачем нужны Generics?

<details>
<summary>Показать ответ</summary>

- Безопасность типов.
- Повторное использование кода.
- Уменьшение явных приведений типов.
- Обнаружение ошибок при компиляции.

</details>

## 3. Что такое Generic-класс?

<details>
<summary>Показать ответ</summary>

Класс, использующий параметр типа.

```java
public class Box<T> {

    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}
```

</details>

## 4. Что означает T?

<details>
<summary>Показать ответ</summary>

T — распространённое обозначение параметра типа.

</details>

## 5. Какие обозначения используются в Generics?

<details>
<summary>Показать ответ</summary>

- T — Type.
- E — Element.
- K — Key.
- V — Value.
- N — Number.

</details>

## 6. Что такое Generic-метод?

<details>
<summary>Показать ответ</summary>

Метод, объявляющий собственный параметр типа.

```java
public static <T> void print(T value) {
    System.out.println(value);
}
```

</details>

## 7. Можно ли использовать примитивы в Generics?

<details>
<summary>Показать ответ</summary>

Нет.

Нужно использовать классы-обёртки.

```java
List<Integer> numbers = new ArrayList<>();
```

</details>

## 8. Что такое Bounded Type Parameter?

<details>
<summary>Показать ответ</summary>

Параметр типа с ограничением.

```java
public class Box<T extends Number> {
}
```

T должен быть Number или его наследником.

</details>

## 9. Что такое Wildcard?

<details>
<summary>Показать ответ</summary>

Символ `?`, обозначающий неизвестный тип.

```java
List<?> elements;
```

</details>

## 10. Что означает ? extends Number?

<details>
<summary>Показать ответ</summary>

Неизвестный тип, являющийся Number
или его наследником.

Подходит для чтения элементов как Number.

</details>

## 11. Что означает ? super Integer?

<details>
<summary>Показать ответ</summary>

Неизвестный тип, являющийся Integer
или его родительским типом.

Позволяет безопасно добавлять Integer.

</details>

## 12. Что такое PECS?

<details>
<summary>Показать ответ</summary>

Producer Extends, Consumer Super.

- extends — когда структура предоставляет элементы.
- super — когда структура принимает элементы.

</details>

## 13. Что такое Type Erasure?

<details>
<summary>Показать ответ</summary>

Механизм стирания параметров типов при компиляции.

Большая часть проверок Generics выполняется
компилятором, а не JVM во время выполнения.

</details>

## 14. Можно ли создать объект через new T()?

<details>
<summary>Показать ответ</summary>

Нет. Конкретный тип T обычно недоступен
во время выполнения.

</details>

## 15. Можно ли создать массив через new T[10]?

<details>
<summary>Показать ответ</summary>

Нет. Java запрещает непосредственное
создание массивов с таким параметром типа.

</details>

## 16. Что такое Raw Type?

<details>
<summary>Показать ответ</summary>

Использование обобщённого класса
без указания параметра типа.

```java
List list = new ArrayList();
```

Такой подход снижает безопасность типов.

</details>

## 17. Является ли List<Integer> наследником List<Number>?

<details>
<summary>Показать ответ</summary>

Нет. Generics в Java инвариантны.

Для совместимости можно использовать:

```java
List<? extends Number> numbers;
```

</details>

## 18. Что такое Diamond Operator?

<details>
<summary>Показать ответ</summary>

Оператор `<>`, позволяющий компилятору
определить параметры типа автоматически.

```java
List<String> names = new ArrayList<>();
```

</details>

## 19. Можно ли использовать несколько параметров типа?

<details>
<summary>Показать ответ</summary>

Да.

```java
public class Pair<K, V> {
    private K key;
    private V value;
}
```

</details>

## 20. Где используются Generics в Spring Boot?

<details>
<summary>Показать ответ</summary>

Например, в Spring Data JPA:

```java
public interface ProductRepository
        extends JpaRepository<Product, Long> {
}
```

- Product — тип сущности.
- Long — тип идентификатора.

</details>