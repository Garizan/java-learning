# Exceptions — вопросы на собеседовании

[Вернуться к содержанию](../README.md)

## 1. Что такое исключение?

Объект, описывающий исключительную ситуацию,
возникающую во время выполнения программы.

## 2. Как выглядит иерархия исключений?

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

## 3. Чем отличаются Checked и Unchecked Exceptions?

Checked Exceptions необходимо обработать
или объявить в сигнатуре метода.

Unchecked Exceptions не требуют обязательной
обработки компилятором.

К unchecked относятся RuntimeException, Error
и их наследники.

## 4. Примеры Checked Exceptions

- IOException
- SQLException
- FileNotFoundException

## 5. Примеры Unchecked Exceptions

- NullPointerException
- ArithmeticException
- IllegalArgumentException
- NumberFormatException
- IndexOutOfBoundsException

## 6. Чем отличается Error от Exception?

Error обычно представляет серьёзные проблемы
JVM или среды выполнения.

Exception представляет исключительные ситуации,
которые приложение может обрабатывать.

## 7. Для чего нужен try?

Для размещения кода, в котором
может возникнуть исключение.

## 8. Для чего нужен catch?

Для перехвата и обработки исключений
соответствующего типа.

## 9. Для чего нужен finally?

Для выполнения завершающего кода,
например освобождения ресурсов.

## 10. Всегда ли выполняется finally?

Нет. Например, finally может не выполниться
при принудительном завершении JVM.

## 11. Чем отличаются throw и throws?

throw используется для выбрасывания исключения.

throws объявляет исключения, которые
может выбросить метод.

```java
throw new IllegalArgumentException("Invalid value");
```

```java
void readFile() throws IOException {
}
```

## 12. Можно ли использовать try без catch?

Да, если присутствует finally.

Также возможен try-with-resources без catch и finally.

## 13. Можно ли использовать несколько catch?

Да.

Более конкретные исключения должны обрабатываться
раньше их родительских типов.

## 14. Что такое multi-catch?

Обработка нескольких типов исключений
в одном блоке catch.

```java
catch (IOException | SQLException e) {
    System.out.println(e.getMessage());
}
```

## 15. Что такое try-with-resources?

Конструкция для автоматического закрытия ресурсов,
реализующих AutoCloseable.

```java
try (FileReader reader = new FileReader("data.txt")) {
    // Работа с файлом
} catch (IOException e) {
    System.out.println(e.getMessage());
}
```

## 16. Как создать собственное исключение?

```java
public class ProductNotFoundException
        extends RuntimeException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}
```

## 17. Что такое Stack Trace?

Информация о последовательности вызовов методов,
связанных с возникновением исключения.

## 18. Что такое NullPointerException?

Исключение, возникающее, например,
при попытке вызвать метод через ссылку null.

## 19. Что такое ClassCastException?

Исключение, возникающее при несовместимом
приведении ссылочного типа.

## 20. Можно ли перехватить Error?

Технически да, но обычно не следует
обрабатывать Error как обычную бизнес-ошибку.

## 21. Почему не рекомендуется использовать пустой catch?

Исключение будет проигнорировано,
что затруднит диагностику проблемы.

## 22. Что произойдёт, если исключение не обработано?

Оно будет передаваться вверх по стеку вызовов.

Если подходящий обработчик не найден,
текущий поток завершится.

## 23. Что такое Exception Propagation?

Передача необработанного исключения
из текущего метода в вызывающий метод.

## 24. Что произойдёт при return внутри finally?

return из finally может заменить результат
предыдущего return или подавить исключение.

Поэтому такой подход не рекомендуется.