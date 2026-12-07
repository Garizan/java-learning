# Abstraction and Interfaces

[Вернуться к содержанию](../README.md)

## 1. Что такое абстракция?

<details>
<summary>Показать ответ</summary>

Выделение важных характеристик объекта
и сокрытие ненужных деталей реализации.

</details>

## 2. Что такое абстрактный класс?

<details>
<summary>Показать ответ</summary>

Класс, объявленный с помощью abstract,
экземпляр которого нельзя создать напрямую.

```java
abstract class Animal {
    abstract void makeSound();
}
```

</details>

## 3. Может ли абстрактный класс иметь обычные методы?

<details>
<summary>Показать ответ</summary>

Да. Он может содержать как абстрактные,
так и реализованные методы.

</details>

## 4. Может ли абстрактный класс иметь конструктор?

<details>
<summary>Показать ответ</summary>

Да. Конструктор используется при создании
объектов дочерних классов.

</details>

## 5. Может ли абстрактный класс не иметь абстрактных методов?

<details>
<summary>Показать ответ</summary>

Да.

</details>

## 6. Что такое интерфейс?

<details>
<summary>Показать ответ</summary>

Интерфейс — тип, определяющий контракт,
которому должны соответствовать его реализации.

```java
public interface PaymentService {
    void pay();
}
```

</details>

## 7. Как реализовать интерфейс?

<details>
<summary>Показать ответ</summary>

```java
public class CardPayment implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Card payment");
    }
}
```

</details>

## 8. Может ли класс реализовывать несколько интерфейсов?

<details>
<summary>Показать ответ</summary>

Да.

```java
class UserService implements Readable, Writable {
}
```

</details>

## 9. Может ли интерфейс иметь конструктор?

<details>
<summary>Показать ответ</summary>

Нет.

</details>

## 10. Может ли интерфейс содержать поля?

<details>
<summary>Показать ответ</summary>

Да, но такие поля неявно являются
public static final.

</details>

## 11. Какие методы может содержать интерфейс?

<details>
<summary>Показать ответ</summary>

- Абстрактные методы.
- Default-методы.
- Static-методы.
- Private-методы начиная с Java 9.

</details>

## 12. Что такое default-метод?

<details>
<summary>Показать ответ</summary>

Метод интерфейса с реализацией.

```java
default void print() {
    System.out.println("Default implementation");
}
```

</details>

## 13. Чем отличается интерфейс от абстрактного класса?

<details>
<summary>Показать ответ</summary>

| Характеристика | Интерфейс | Абстрактный класс |
|----------------|-----------|-------------------|
| Конструктор | Нет | Да |
| Поля экземпляра | Нет | Да |
| Реализованные методы | Да | Да |
| Множественная реализация | Да | Нет |
| Создание объекта напрямую | Нет | Нет |

</details>

## 14. Когда использовать интерфейс?

<details>
<summary>Показать ответ</summary>

Когда необходимо определить общий контракт
для различных реализаций.

</details>

## 15. Когда использовать абстрактный класс?

<details>
<summary>Показать ответ</summary>

Когда связанные классы должны иметь
общее состояние и общую реализацию.

</details>

## 16. Может ли интерфейс наследовать другой интерфейс?

<details>
<summary>Показать ответ</summary>

Да. Интерфейс может наследовать несколько интерфейсов.

</details>

## 17. Что такое функциональный интерфейс?

<details>
<summary>Показать ответ</summary>

Интерфейс с одним абстрактным методом
с учётом правил Java для методов Object.

Пример:

```java
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}
```

</details>

## 18. Что такое Marker Interface?

<details>
<summary>Показать ответ</summary>

Интерфейс без собственных методов,
используемый для обозначения свойства типа.

Пример: Serializable.

</details>

## 19. Что произойдёт, если два интерфейса имеют одинаковые конфликтующие default-методы?

<details>
<summary>Показать ответ</summary>

Реализующий класс должен явно переопределить метод
и разрешить конфликт.

</details>

## 20. Что означает Program to an Interface?

<details>
<summary>Показать ответ</summary>

Использование абстрактных типов вместо
привязки к конкретным реализациям.

```java
List<String> products = new ArrayList<>();
```

</details>