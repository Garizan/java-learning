# Spring Framework — IoC, DI и Spring Beans

[Вернуться к содержанию](../README.md)

## 1. Что такое Spring Framework?

<details>
<summary>Показать ответ</summary>

Фреймворк для разработки Java-приложений.

Предоставляет управление объектами, зависимостями,
транзакциями и веб-инфраструктурой.

</details>

## 2. Чем Spring Boot отличается от Spring Framework?

<details>
<summary>Показать ответ</summary>

Spring Framework предоставляет основную инфраструктуру.

Spring Boot упрощает настройку и запуск Spring-приложений
с помощью автоконфигурации и Starter-зависимостей.

Spring Boot построен на основе Spring Framework.

</details>

## 3. Что такое IoC?

<details>
<summary>Показать ответ</summary>

Inversion of Control — инверсия управления.

Принцип передачи управления созданием объектов
и их зависимостями внешнему механизму.

В Spring эту работу выполняет IoC Container.

</details>

## 4. Что такое Dependency Injection?

<details>
<summary>Показать ответ</summary>

Механизм внедрения зависимостей.

Объект получает необходимые зависимости извне,
а не создаёт их самостоятельно.

```java
@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }
}
```

</details>

## 5. Чем IoC отличается от DI?

<details>
<summary>Показать ответ</summary>

IoC — принцип инверсии управления.

DI — один из механизмов реализации IoC.

</details>

## 6. Что такое Spring Bean?

<details>
<summary>Показать ответ</summary>

Объект, зарегистрированный и управляемый
Spring IoC Container.

```java
@Service
public class ProductService {
}
```

</details>

## 7. Что такое ApplicationContext?

<details>
<summary>Показать ответ</summary>

Расширенный интерфейс Spring-контейнера.

Управляет Bean, зависимостями, событиями
и ресурсами приложения.

```java
ProductService service =
        context.getBean(ProductService.class);
```

</details>

## 8. Какие виды Dependency Injection существуют?

<details>
<summary>Показать ответ</summary>

- Constructor Injection.
- Setter Injection.
- Field Injection.

Для обязательных зависимостей обычно
рекомендуется Constructor Injection.

</details>

## 9. Почему рекомендуется Constructor Injection?

<details>
<summary>Показать ответ</summary>

- Зависимости явно определены.
- Можно использовать final.
- Упрощается unit-тестирование.
- Обязательные зависимости передаются при создании объекта.

</details>

## 10. Обязательно ли использовать @Autowired?

<details>
<summary>Показать ответ</summary>

Нет, если у Spring-компонента только один конструктор.

Spring автоматически использует этот конструктор.

</details>

## 11. Что такое @Component?

<details>
<summary>Показать ответ</summary>

Аннотация для регистрации класса как Spring-компонента
при соответствующем сканировании.

```java
@Component
public class ProductValidator {
}
```

</details>

## 12. Чем отличаются @Service и @Repository?

<details>
<summary>Показать ответ</summary>

@Service обозначает компонент бизнес-логики.

@Repository обозначает компонент доступа к данным
и может участвовать в преобразовании исключений
доступа к данным.

</details>

## 13. Чем @Component отличается от @Bean?

<details>
<summary>Показать ответ</summary>

@Component используется над классом.

@Bean используется над методом, возвращаемый
объект которого регистрируется в Spring-контейнере.

```java
@Bean
public Clock clock() {
    return Clock.systemUTC();
}
```

</details>

## 14. Что такое @Configuration?

<details>
<summary>Показать ответ</summary>

Аннотация класса конфигурации Spring.

Может содержать методы, помеченные @Bean.

```java
@Configuration
public class AppConfig {

    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
```

</details>

## 15. Что такое @Primary?

<details>
<summary>Показать ответ</summary>

Указывает предпочтительный Bean среди нескольких
подходящих кандидатов для одиночной зависимости.

```java
@Primary
@Service
public class EmailNotificationService
        implements NotificationService {
}
```

</details>

## 16. Что такое @Qualifier?

<details>
<summary>Показать ответ</summary>

Позволяет явно уточнить, какой Bean необходимо внедрить.

```java
public OrderService(
        @Qualifier("smsNotificationService")
        NotificationService notification
) {
    this.notification = notification;
}
```

</details>

## 17. Что такое Bean Scope?

<details>
<summary>Показать ответ</summary>

Область существования Bean.

Основные Scope:

- singleton
- prototype
- request
- session
- application
- websocket

Последние четыре используются в соответствующих
веб-контекстах.

</details>

## 18. Какой Scope используется по умолчанию?

<details>
<summary>Показать ответ</summary>

Singleton.

Один экземпляр на определение Bean
в Spring-контейнере.

</details>

## 19. Чем Singleton отличается от Prototype?

<details>
<summary>Показать ответ</summary>

Singleton повторно использует один экземпляр Bean.

Prototype создаёт новый экземпляр при каждом
запросе Bean из контейнера.

```java
@Component
@Scope("prototype")
public class TestBean {
}
```

</details>

## 20. Является ли Singleton потокобезопасным?

<details>
<summary>Показать ответ</summary>

Нет, не обязательно.

Scope не обеспечивает потокобезопасность.

Spring-сервисы обычно проектируют без изменяемого
состояния конкретного пользователя.

</details>

## 21. Что такое @PostConstruct?

<details>
<summary>Показать ответ</summary>

Аннотация метода инициализации.

Метод вызывается после внедрения зависимостей.

```java
@PostConstruct
public void init() {
    System.out.println("Initialized");
}
```

</details>

## 22. Что такое @PreDestroy?

<details>
<summary>Показать ответ</summary>

Аннотация метода освобождения ресурсов
перед управляемым уничтожением Bean.

```java
@PreDestroy
public void destroy() {
    System.out.println("Destroyed");
}
```

Для prototype Bean автоматическое уничтожение
контейнером обычно не выполняется.

</details>

## 23. Что такое Component Scan?

<details>
<summary>Показать ответ</summary>

Механизм поиска компонентов Spring
в указанных пакетах.

По умолчанию Spring Boot сканирует пакет главного
класса приложения и его вложенные пакеты.

</details>

## 24. Из чего состоит @SpringBootApplication?

<details>
<summary>Показать ответ</summary>

- @SpringBootConfiguration
- @EnableAutoConfiguration
- @ComponentScan

</details>

## 25. Что такое Circular Dependency?

<details>
<summary>Показать ответ</summary>

Циклическая зависимость между Bean.

Например:

ServiceA зависит от ServiceB,
а ServiceB зависит от ServiceA.

Обычно решается изменением архитектуры
и разделением ответственности классов.

</details>
