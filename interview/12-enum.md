# Enum — вопросы на собеседовании

[Вернуться к содержанию](../README.md)

## 1. Что такое enum?

Специальный тип Java, представляющий
фиксированный набор именованных констант.

```java
public enum OrderStatus {
    NEW,
    PAID,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
```

## 2. Зачем использовать enum вместо String?

- Безопасность типов.
- Ограниченный набор значений.
- Проверка компилятором.
- Уменьшение количества ошибок.

## 3. Как сравнивать значения enum?

Обычно используется оператор ==.

```java
if (status == OrderStatus.PAID) {
    System.out.println("Paid");
}
```

## 4. Что делает values()?

Возвращает массив всех констант перечисления.

```java
OrderStatus[] statuses = OrderStatus.values();
```

## 5. Что делает valueOf()?

Возвращает константу enum по её точному имени.

```java
OrderStatus status = OrderStatus.valueOf("PAID");
```

## 6. Что произойдёт при передаче неправильного имени в valueOf()?

Возникнет IllegalArgumentException.

## 7. Что делает name()?

Возвращает объявленное имя константы.

## 8. Что делает ordinal()?

Возвращает позицию константы,
начиная с нуля.

## 9. Может ли enum содержать поля и методы?

Да.

```java
public enum Role {

    ADMIN("Administrator"),
    USER("Regular user");

    private final String description;

    Role(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
```

## 10. Может ли enum иметь конструктор?

Да. Конструктор enum не может быть public или protected.

## 11. Можно ли создать enum через new?

Нет. Экземпляры enum определяются
его объявленными константами.

## 12. Может ли enum наследовать другой класс?

Нет. Enum неявно наследуется от java.lang.Enum.

## 13. Может ли enum реализовывать интерфейсы?

Да.

## 14. Можно ли использовать enum в switch?

Да.

```java
switch (status) {
    case NEW -> System.out.println("New order");
    case PAID -> System.out.println("Paid order");
    default -> System.out.println("Other status");
}
```

## 15. Как хранить enum в базе данных через JPA?

```java
@Enumerated(EnumType.STRING)
private OrderStatus status;
```

STRING обычно предпочтительнее ORDINAL,
поскольку изменение порядка констант
не меняет смысл сохранённых значений.