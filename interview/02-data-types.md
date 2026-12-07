# Data Types — вопросы на собеседовании

[Вернуться к содержанию](../README.md)

## 1. Какие типы данных существуют в Java?

<details>
<summary>Показать ответ</summary>

Типы данных делятся на:

- Примитивные.
- Ссылочные.

</details>

## 2. Какие примитивные типы существуют в Java?

<details>
<summary>Показать ответ</summary>

| Тип | Размер |
|-----|--------|
| byte | 8 бит |
| short | 16 бит |
| int | 32 бита |
| long | 64 бита |
| float | 32 бита |
| double | 64 бита |
| char | 16 бит |
| boolean | Не определён спецификацией |

</details>

## 3. Чем примитивные типы отличаются от ссылочных?

<details>
<summary>Показать ответ</summary>

Примитивные переменные содержат непосредственно значения.

Ссылочные переменные содержат ссылки на объекты
или значение null.

</details>

## 4. Является ли String примитивным типом?

<details>
<summary>Показать ответ</summary>

Нет. String является классом и ссылочным типом.

</details>

## 5. Что такое переменная?

<details>
<summary>Показать ответ</summary>

Переменная — именованная область хранения значения
определённого типа.

```java
int age = 20;
String name = "Alex";
```

</details>

## 6. Что такое приведение типов?

<details>
<summary>Показать ответ</summary>

Преобразование значения одного типа в другой.

```java
int number = 10;
double result = number;
```

</details>

## 7. Что такое Widening Casting?

<details>
<summary>Показать ответ</summary>

Автоматическое расширяющее преобразование.

```java
int number = 100;
long result = number;
```

Некоторые расширяющие преобразования могут
приводить к потере точности.

</details>

## 8. Что такое Narrowing Casting?

<details>
<summary>Показать ответ</summary>

Явное сужающее преобразование.

```java
double number = 10.75;
int result = (int) number;
```

Результат: 10.

</details>

## 9. Что такое Wrapper Classes?

<details>
<summary>Показать ответ</summary>

Классы-обёртки для примитивных типов.

| Примитив | Обёртка |
|----------|---------|
| byte | Byte |
| short | Short |
| int | Integer |
| long | Long |
| float | Float |
| double | Double |
| char | Character |
| boolean | Boolean |

</details>

## 10. Что такое Autoboxing?

<details>
<summary>Показать ответ</summary>

Автоматическое преобразование примитива
в соответствующий класс-обёртку.

```java
Integer number = 10;
```

</details>

## 11. Что такое Unboxing?

<details>
<summary>Показать ответ</summary>

Автоматическое преобразование объекта-обёртки
в примитивное значение.

```java
Integer number = 10;
int result = number;
```

</details>

## 12. Что произойдёт при unboxing значения null?

<details>
<summary>Показать ответ</summary>

Возникнет NullPointerException.

```java
Integer number = null;
int result = number;
```

</details>

## 13. Что такое переполнение?

<details>
<summary>Показать ответ</summary>

Ситуация, когда результат целочисленной операции
выходит за диапазон допустимых значений типа.

```java
int number = Integer.MAX_VALUE;
number++;
```

Результат: Integer.MIN_VALUE.

</details>

## 14. Что такое var?

<details>
<summary>Показать ответ</summary>

var позволяет компилятору автоматически определить
тип локальной переменной.

```java
var name = "Java";
var number = 100;
```

Java при этом остаётся строго типизированным языком.

</details>

## 15. Почему для денег лучше использовать BigDecimal?

<details>
<summary>Показать ответ</summary>

float и double могут иметь погрешности
при представлении десятичных чисел.

BigDecimal позволяет выполнять точные десятичные вычисления.

```java
BigDecimal price = new BigDecimal("19.99");
```

</details>

## 16. Что такое null?

<details>
<summary>Показать ответ</summary>

null означает отсутствие ссылки на объект.

Примитивные типы не могут иметь значение null.

</details>

## 17. Какие значения имеют поля класса по умолчанию?

<details>
<summary>Показать ответ</summary>

- Целочисленные типы — 0.
- float и double — 0.0.
- boolean — false.
- char — символ с кодом 0.
- Ссылочные типы — null.

Локальные переменные необходимо инициализировать
перед использованием.

</details>