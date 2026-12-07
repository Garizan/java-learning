# Exceptions — вопросы на собеседовании

[Вернуться к содержанию](../README.md)

## 1. Что такое исключение?

<details>
<summary>Показать ответ</summary>

Объект, описывающий исключительную ситуацию,
возникающую во время выполнения программы.

</details>

## 2. Как выглядит иерархия исключений?

<details>
<summary>Показать ответ</summary>

```text
Throwable
├── Error
└── Exception
    ├── IOException
    ├── SQLException
    └── RuntimeException
        ├── NullPointerException
        ├── ArithmeticException
        └── IllegalArgumentException
```

</details>

## 3. Чем отличаются Checked и Unchecked Exceptions?

<details>
<summary>Показать ответ</summary>

Checked Exceptions необходимо обработать
или объявить с помощью throws в объявлении метода.

Unchecked Exceptions не требуют обязательной
обработки компилятором.

К unchecked относятся RuntimeException, Error
и их наследники.

</details>

## 4. Примеры Checked Exceptions

<details>
<summary>Показать ответ</summary>

- IOException
- SQLException
- FileNotFoundException

</details>

## 5. Примеры Unchecked Exceptions

<details>
<summary>Показать ответ</summary>

- NullPointerException
- ArithmeticException
- IllegalArgumentException
- NumberFormatException
- IndexOutOfBoundsException

</details>

## 6. Чем отличается Error от Exception?

<details>
<summary>Показать ответ</summary>

Error обычно представляет серьёзные проблемы
JVM или среды выполнения.

Exception представляет исключительные ситуации,
которые приложение может обрабатывать.

</details>

## 7. Для чего нужен try?

<details>
<summary>Показать ответ</summary>

Для размещения кода, в котором
может возникнуть исключение.

</details>

## 8. Для чего нужен catch?

<details>
<summary>Показать ответ</summary>

Для перехвата и обработки исключений
соответствующего типа.

</details>

## 9. Для чего нужен finally?

<details>
<summary>Показать ответ</summary>

Для выполнения завершающего кода,
например освобождения ресурсов.

</details>

## 10. Всегда ли выполняется finally?

<details>
<summary>Показать ответ</summary>

Нет. Например, finally может не выполниться
при принудительном завершении JVM.

</details>

## 11. Чем отличаются throw и throws?

<details>
<summary>Показать ответ</summary>

`throw` используется для выбрасывания исключения.

`throws` объявляет исключения, которые
может выбросить метод.

```java
throw new IllegalArgumentException("Invalid value");
```

```java
void readFile() throws IOException {
}
```

</details>

## 12. Можно ли использовать try без catch?

<details>
<summary>Показать ответ</summary>

Да, если присутствует finally.

Также возможен try-with-resources без catch и finally.

</details>

## 13. Можно ли использовать несколько catch?

<details>
<summary>Показать ответ</summary>

Да.

Более конкретные исключения должны обрабатываться
раньше их родительских типов.

</details>

## 14. Что такое multi-catch?

<details>
<summary>Показать ответ</summary>

Обработка нескольких типов исключений
в одном блоке catch.

```java
catch (IOException | SQLException e) {
    System.out.println(e.getMessage());
}
```

</details>

## 15. Что такое try-with-resources?

<details>
<summary>Показать ответ</summary>

Конструкция для автоматического закрытия ресурсов,
реализующих AutoCloseable.

```java
try (FileReader reader = new FileReader("data.txt")) {
    // Работа с файлом
} catch (IOException e) {
    System.out.println(e.getMessage());
}
```

</details>

## 16. Как создать собственное исключение?

<details>
<summary>Показать ответ</summary>

```java
public class ProductNotFoundException
        extends RuntimeException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}
```

</details>

## 17. Что такое Stack Trace?

<details>
<summary>Показать ответ</summary>

Информация о последовательности вызовов методов,
связанных с возникновением исключения.

</details>

## 18. Что такое NullPointerException?

<details>
<summary>Показать ответ</summary>

Исключение, возникающее, например,
при попытке вызвать метод через ссылку null.

</details>

## 19. Что такое ClassCastException?

<details>
<summary>Показать ответ</summary>

Исключение, возникающее при несовместимом
приведении ссылочного типа.

</details>

## 20. Можно ли перехватить Error?

<details>
<summary>Показать ответ</summary>

Технически да, но обычно не следует
обрабатывать Error как обычную бизнес-ошибку.

</details>

## 21. Почему не рекомендуется использовать пустой catch?

<details>
<summary>Показать ответ</summary>

Исключение будет проигнорировано,
что затруднит диагностику проблемы.

</details>

## 22. Что произойдёт, если исключение не обработано?

<details>
<summary>Показать ответ</summary>

Оно будет передаваться вверх по стеку вызовов.

Если подходящий обработчик не найден,
текущий поток завершится.

</details>

## 23. Что такое Exception Propagation?

<details>
<summary>Показать ответ</summary>

Передача необработанного исключения
из текущего метода в вызывающий метод.

</details>

## 24. Что произойдёт при return внутри finally?

<details>
<summary>Показать ответ</summary>

return из finally может заменить результат
предыдущего return или подавить исключение.

Поэтому такой подход не рекомендуется.

</details>