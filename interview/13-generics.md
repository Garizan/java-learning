# Generics — вопросы на собеседовании

[Вернуться к содержанию](../README.md)

## 1. Что такое Generics?

Механизм параметризации типов,
позволяющий создавать универсальные классы,
интерфейсы и методы.

## 2. Зачем нужны Generics?

- Безопасность типов.
- Повторное использование кода.
- Уменьшение явных приведений типов.
- Обнаружение ошибок при компиляции.

## 3. Что такое Generic-класс?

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

## 4. Что означает T?

T — распространённое обозначение параметра типа.

## 5. Какие обозначения используются в Generics?

- T — Type.
- E — Element.
- K — Key.
- V — Value.
- N — Number.

## 6. Что такое Generic-метод?

Метод, объявляющий собственный параметр типа.

```java
public static <T> void print(T value) {
    System.out.println(value);
}
```

## 7. Можно ли использовать примитивы в Generics?

Нет.

Нужно использовать классы-обёртки.

```java
List<Integer> numbers = new ArrayList<>();
```

## 8. Что такое Bounded Type Parameter?

Параметр типа с ограничением.

```java
public class Box<T extends Number> {
}
```

T должен быть Number или его наследником.

## 9. Что такое Wildcard?

Символ ?, обозначающий неизвестный тип.

```java
List<?> elements;
```

## 10. Что означает ? extends Number?

Неизвестный тип, являющийся Number
или его наследником.

Подходит для чтения элементов как Number.

## 11. Что означает ? super Integer?

Неизвестный тип, являющийся Integer
или его родительским типом.

Позволяет безопасно добавлять Integer.

## 12. Что такое PECS?

Producer Extends, Consumer Super.

- extends — когда структура предоставляет элементы.
- super — когда структура принимает элементы.

## 13. Что такое Type Erasure?

Механизм стирания параметров типов при компиляции.

Большая часть проверок Generics выполняется
компилятором, а не JVM во время выполнения.

## 14. Можно ли создать объект через new T()?

Нет. Конкретный тип T обычно недоступен
во время выполнения.

## 15. Можно ли создать массив через new T[10]?

Нет. Java запрещает непосредственное
создание массивов с таким параметром типа.

## 16. Что такое Raw Type?

Использование обобщённого класса
без указания параметра типа.

```java
List list = new ArrayList();
```

Такой подход снижает безопасность типов.

## 17. Является ли List<Integer> наследником List<Number>?

Нет. Generics в Java инвариантны.

Для совместимости можно использовать:

```java
List<? extends Number> numbers;
```

## 18. Что такое Diamond Operator?

Оператор <>, позволяющий компилятору
определить параметры типа автоматически.

```java
List<String> names = new ArrayList<>();
```

## 19. Можно ли использовать несколько параметров типа?

Да.

```java
public class Pair<K, V> {
    private K key;
    private V value;
}
```

## 20. Где используются Generics в Spring Boot?

Например, в Spring Data JPA:

```java
public interface ProductRepository
        extends JpaRepository<Product, Long> {
}
```

Product — тип сущности.
Long — тип идентификатора.