# Loops and Arrays

[Вернуться к содержанию](../README.md)

## 1. Какие циклы существуют в Java?

<details>
<summary>Показать ответ</summary>

- for
- while
- do-while
- for-each

</details>

## 2. Чем отличается while от do-while?

<details>
<summary>Показать ответ</summary>

while проверяет условие перед выполнением тела цикла.

do-while проверяет условие после выполнения тела,
поэтому выполняется минимум один раз.

</details>

## 3. Что делает break?

<details>
<summary>Показать ответ</summary>

Завершает выполнение ближайшего цикла или switch.

</details>

## 4. Что делает continue?

<details>
<summary>Показать ответ</summary>

Пропускает оставшуюся часть текущей итерации
и переходит к следующей.

</details>

## 5. Что такое массив?

<details>
<summary>Показать ответ</summary>

Массив — объект, содержащий фиксированное количество
элементов одного объявленного типа.

```java
int[] numbers = {10, 20, 30};
```

</details>

## 6. С какого индекса начинается массив?

<details>
<summary>Показать ответ</summary>

С индекса 0.

</details>

## 7. Как получить длину массива?

<details>
<summary>Показать ответ</summary>

```java
numbers.length
```

</details>

## 8. Можно ли изменить размер массива?

<details>
<summary>Показать ответ</summary>

Нет. Размер массива фиксируется при его создании.

Можно создать новый массив и скопировать элементы.

</details>

## 9. Что произойдёт при обращении к несуществующему индексу?

<details>
<summary>Показать ответ</summary>

Возникнет ArrayIndexOutOfBoundsException.

</details>

## 10. Что такое for-each?

<details>
<summary>Показать ответ</summary>

Упрощённый цикл для перебора элементов массива
или объекта, реализующего Iterable.

```java
for (int number : numbers) {
    System.out.println(number);
}
```

</details>

## 11. Чем отличается for от for-each?

<details>
<summary>Показать ответ</summary>

for позволяет управлять индексом и направлением обхода.

for-each удобен для последовательного перебора элементов.

</details>

## 12. Что такое двумерный массив?

<details>
<summary>Показать ответ</summary>

Массив, элементы которого являются массивами.

```java
int[][] matrix = {
    {1, 2},
    {3, 4}
};
```

</details>

## 13. Как отсортировать массив?

<details>
<summary>Показать ответ</summary>

```java
Arrays.sort(numbers);
```

</details>

## 14. Как вывести массив?

<details>
<summary>Показать ответ</summary>

```java
System.out.println(Arrays.toString(numbers));
```

</details>

## 15. Как сравнить содержимое двух массивов?

<details>
<summary>Показать ответ</summary>

```java
Arrays.equals(firstArray, secondArray);
```

Для вложенных массивов используется Arrays.deepEquals().

</details>

## 16. Как скопировать массив?

<details>
<summary>Показать ответ</summary>

```java
int[] copy = Arrays.copyOf(numbers, numbers.length);
```

</details>

## 17. Чем массив отличается от ArrayList?

<details>
<summary>Показать ответ</summary>

- Массив имеет фиксированный размер.
- ArrayList имеет динамический размер.
- Массив может хранить примитивы.
- ArrayList хранит ссылки на объекты.

</details>

## 18. Как найти максимальный элемент массива?

<details>
<summary>Показать ответ</summary>

Необходимо пройти по массиву и сохранять
максимальное найденное значение.

```java
int max = numbers[0];

for (int number : numbers) {
    if (number > max) {
        max = number;
    }
}
```

Перед выполнением необходимо убедиться,
что массив не пустой.

</details>