# Enum — вопросы на собеседовании

[Вернуться к содержанию](../README.md)

## 1. Что такое enum?

<details>
<summary>Показать ответ</summary>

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

</details>

## 2. Зачем использовать enum вместо String?

<details>
<summary>Показать ответ</summary>

- Безопасность типов.
- Ограниченный набор значений.
- Проверка компилятором.
- Уменьшение количества ошибок.

</details>

## 3. Как сравнивать значения enum?

<details>
<summary>Показать ответ</summary>

Обычно используется оператор `==`.

```java
if (status == OrderStatus.PAID) {
    System.out.println("Paid");
}
```

</details>

## 4. Что делает values()?

<details>
<summary>Показать ответ</summary>

Возвращает массив всех констант перечисления.

```java
OrderStatus[] statuses = OrderStatus.values();
```

</details>

## 5. Что делает valueOf()?

<details>
<summary>Показать ответ</summary>

Возвращает константу enum по её точному имени.

```java
OrderStatus status = OrderStatus.valueOf("PAID");
```

</details>

## 6. Что произойдёт при передаче неправильного имени в valueOf()?

<details>
<summary>Показать ответ</summary>

Возникнет IllegalArgumentException.

</details>

## 7. Что делает name()?

<details>
<summary>Показать ответ</summary>

Возвращает объявленное имя константы.

</details>

## 8. Что делает ordinal()?

<details>
<summary>Показать ответ</summary>

Возвращает позицию константы,
начиная с нуля.

</details>

## 9. Может ли enum содержать поля и методы?

<details>
<summary>Показать ответ</summary>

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

</details>

## 10. Может ли enum иметь конструктор?

<details>
<summary>Показать ответ</summary>

Да. Конструктор enum не может быть public или protected.

</details>

## 11. Можно ли создать enum через new?

<details>
<summary>Показать ответ</summary>

Нет. Экземпляры enum определяются
его объявленными константами.

</details>

## 12. Может ли enum наследовать другой класс?

<details>
<summary>Показать ответ</summary>

Нет. Enum неявно наследуется от java.lang.Enum.

</details>

## 13. Может ли enum реализовывать интерфейсы?

<details>
<summary>Показать ответ</summary>

Да.

</details>

## 14. Можно ли использовать enum в switch?

<details>
<summary>Показать ответ</summary>

Да.

```java
switch (status) {
    case NEW -> System.out.println("New order");
    case PAID -> System.out.println("Paid order");
    default -> System.out.println("Other status");
}
```

</details>

## 15. Как хранить enum в базе данных через JPA?

<details>
<summary>Показать ответ</summary>

```java
@Enumerated(EnumType.STRING)
private OrderStatus status;
```

STRING обычно предпочтительнее ORDINAL,
поскольку изменение порядка констант
не меняет смысл сохранённых значений.

</details>