# Object and String

[Вернуться к содержанию](../README.md)

## 1. Что такое Object?

<details>
<summary>Показать ответ</summary>

Object — корневой класс иерархии классов Java.

</details>

## 2. Какие основные методы содержит Object?

<details>
<summary>Показать ответ</summary>

- equals()
- hashCode()
- toString()
- getClass()
- clone()
- wait()
- notify()
- notifyAll()

</details>

## 3. Чем отличаются == и equals()?

<details>
<summary>Показать ответ</summary>

Для ссылочных типов:

- `==` сравнивает идентичность объектов.
- `equals()` проверяет логическое равенство
  согласно реализации метода.

</details>

## 4. Что делает equals() по умолчанию?

<details>
<summary>Показать ответ</summary>

Сравнивает идентичность объектов.

</details>

## 5. Какие правила должен соблюдать equals()?

<details>
<summary>Показать ответ</summary>

- Рефлексивность.
- Симметричность.
- Транзитивность.
- Согласованность.
- Сравнение ненулевого объекта с null возвращает false.

</details>

## 6. Что такое hashCode()?

<details>
<summary>Показать ответ</summary>

Метод, возвращающий целочисленный хеш-код объекта.

Используется, в частности, хеш-коллекциями.

</details>

## 7. Как связаны equals() и hashCode()?

<details>
<summary>Показать ответ</summary>

Если два объекта равны по equals(),
их hashCode() должны совпадать.

Одинаковые hashCode() не гарантируют равенства объектов.

</details>

## 8. Что такое коллизия?

<details>
<summary>Показать ответ</summary>

Ситуация, когда разные объекты
имеют одинаковый хеш-код.

</details>

## 9. Что будет, если переопределить equals(), но не переопределить hashCode()?

<details>
<summary>Показать ответ</summary>

Может нарушиться контракт равенства,
из-за чего HashSet и HashMap будут
некорректно работать с равными объектами.

</details>

## 10. Для чего нужен toString()?

<details>
<summary>Показать ответ</summary>

Для получения строкового представления объекта.

</details>

## 11. Что такое String?

<details>
<summary>Показать ответ</summary>

Неизменяемый класс для работы со строками.

</details>

## 12. Почему String является immutable?

<details>
<summary>Показать ответ</summary>

Содержимое объекта String нельзя изменить
после его создания.

Строковые операции возвращают новые строки
или существующие неизменённые объекты.

</details>

## 13. Что такое String Pool?

<details>
<summary>Показать ответ</summary>

Механизм хранения и переиспользования
интернированных строк.

</details>

## 14. Что выведет следующий код?

```java
String a = "Java";
String b = "Java";

System.out.println(a == b);
```

<details>
<summary>Показать ответ</summary>

Результат: true.

Обе переменные ссылаются на одну интернированную строку.

</details>

## 15. Что выведет следующий код?

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);
System.out.println(a.equals(b));
```

<details>
<summary>Показать ответ</summary>

Результат:

```text
false
true
```

</details>

## 16. Что делает intern()?

<details>
<summary>Показать ответ</summary>

Возвращает каноническое представление строки
из String Pool.

</details>

## 17. Чем отличаются String, StringBuilder и StringBuffer?

<details>
<summary>Показать ответ</summary>

| Класс | Изменяемый | Синхронизация методов |
|-------|------------|-----------------------|
| String | Нет | Не требуется для неизменяемого состояния |
| StringBuilder | Да | Нет |
| StringBuffer | Да | Да |

</details>

## 18. Когда использовать StringBuilder?

<details>
<summary>Показать ответ</summary>

При многократном изменении или построении строки,
например внутри цикла.

```java
StringBuilder builder = new StringBuilder();

builder.append("Java");
builder.append(" Backend");
```

</details>

## 19. Что делает Objects.equals()?

<details>
<summary>Показать ответ</summary>

Безопасно сравнивает объекты с учётом null.

```java
Objects.equals(null, null);   // true
Objects.equals("Java", null); // false
```

</details>

## 20. Почему нельзя изменять поля, участвующие в hashCode(), у ключа HashMap?

<details>
<summary>Показать ответ</summary>

После изменения хеш-кода объект может стать
недоступным для обычного поиска по ключу.

</details>

## 21. Что возвращает getClass()?

<details>
<summary>Показать ответ</summary>

Объект Class, представляющий фактический класс объекта.

</details>

## 22. Чем отличается equals() от equalsIgnoreCase()?

<details>
<summary>Показать ответ</summary>

equals() сравнивает строки с учётом регистра.

equalsIgnoreCase() сравнивает строки без учёта регистра.

</details>

## 23. Чем отличается isEmpty() от isBlank()?

<details>
<summary>Показать ответ</summary>

isEmpty() проверяет, равна ли длина строки нулю.

isBlank() проверяет, является ли строка пустой
или состоит только из пробельных символов.

</details>

## 24. Почему String часто используется как ключ HashMap?

<details>
<summary>Показать ответ</summary>

String неизменяемый и имеет корректно реализованные
equals() и hashCode().

</details>