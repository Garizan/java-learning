# Урок №16. Algorithms and Data Structures

[Вернуться к содержанию](../README.md)

## Цель занятия

Изучение распространённых алгоритмических задач,
выбор подходящих структур данных и анализ
временной и пространственной сложности алгоритмов.

## Изученные темы

- Big O Notation
- Brute Force
- Two Sum
- HashMap
- HashSet
- LinkedHashMap
- Two Pointers
- Anagram
- Palindrome
- Valid Parentheses
- First Unique Character

## Сложность алгоритмов

| Сложность | Название | Пример |
|---|---|---|
| O(1) | Константная | Доступ по индексу |
| O(log n) | Логарифмическая | Binary Search |
| O(n) | Линейная | Перебор массива |
| O(n log n) | Линейно-логарифмическая | Merge Sort |
| O(n²) | Квадратичная | Bubble Sort |

## Выбор структуры данных

| Задача | Структура данных |
|---|---|
| Поиск дубликатов | HashSet |
| Подсчёт частоты | HashMap |
| Сохранение порядка | LinkedHashMap |
| Проверка скобок | ArrayDeque |
| Поиск пары чисел | HashMap |
| Хранение уникальных значений | Set |

## Примеры кода

### Two Sum

```java
public static int[] twoSum(int[] nums, int target) {

    Map<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {

        int complement = target - nums[i];

        if (map.containsKey(complement)) {
            return new int[]{map.get(complement), i};
        }

        map.put(nums[i], i);
    }

    return new int[0];
}
```

Временная сложность: O(n) в среднем.

Пространственная сложность: O(n).

### Поиск дубликатов

```java
public static boolean containsDuplicate(int[] nums) {

    Set<Integer> seen = new HashSet<>();

    for (int number : nums) {

        if (!seen.add(number)) {
            return true;
        }
    }

    return false;
}
```

### Проверка палиндрома

```java
public static boolean isPalindrome(String text) {

    int left = 0;
    int right = text.length() - 1;

    while (left < right) {

        if (text.charAt(left) != text.charAt(right)) {
            return false;
        }

        left++;
        right--;
    }

    return true;
}
```

---

## Возможные вопросы на собеседовании

<details>
<summary><b>1. Что такое Big O?</b></summary>

Big O — обозначение, описывающее асимптотический рост
сложности алгоритма при увеличении входных данных.

</details>

<details>
<summary><b>2. Что такое Brute Force?</b></summary>

Метод решения задачи путём полного перебора
возможных вариантов.

Обычно является простым, но не всегда эффективным
решением.

</details>

<details>
<summary><b>3. Как оптимизировать Two Sum с O(n²) до O(n)?</b></summary>

Использовать HashMap для хранения ранее просмотренных
чисел и их индексов.

Для каждого числа необходимо найти:

```java
int complement = target - nums[i];
```

Поиск в HashMap выполняется в среднем за O(1),
поэтому общая средняя сложность составляет O(n).

</details>

<details>
<summary><b>4. Почему HashSet подходит для поиска дубликатов?</b></summary>

HashSet хранит только уникальные элементы.

Проверка наличия и добавление элемента выполняются
в среднем за O(1).

</details>

<details>
<summary><b>5. Что возвращает HashSet.add(), если элемент уже существует?</b></summary>

Метод возвращает false.

```java
Set<Integer> set = new HashSet<>();

set.add(10); // true
set.add(10); // false
```

</details>

<details>
<summary><b>6. Чем HashMap отличается от LinkedHashMap?</b></summary>

HashMap не гарантирует порядок обхода элементов.

LinkedHashMap по умолчанию сохраняет порядок
добавления ключей.

</details>

<details>
<summary><b>7. Что такое Two Pointers?</b></summary>

Алгоритмический подход, при котором используются
два указателя для обработки массива или строки.

Например, при проверке палиндрома один указатель
находится в начале, другой — в конце строки.

</details>

<details>
<summary><b>8. Как проверить правильность вложенных скобок?</b></summary>

Использовать стек, работающий по принципу LIFO.

Открывающие скобки добавляются в стек.

Закрывающая скобка должна соответствовать последней
открывающей скобке.

В конце стек должен быть пустым.

</details>

<details>
<summary><b>9. Что такое пространственная сложность?</b></summary>

Оценка роста объёма памяти, используемой алгоритмом,
при увеличении размера входных данных.

</details>

<details>
<summary><b>10. Всегда ли HashMap лучше вложенных циклов?</b></summary>

Нет.

HashMap позволяет ускорить многие алгоритмы,
но требует дополнительной памяти.

Выбор зависит от ограничений задачи.

</details>

<details>
<summary><b>11. Как сравнить содержимое двух массивов в Java?</b></summary>

Использовать Arrays.equals().

```java
Arrays.equals(array1, array2);
```

Оператор == сравнивает ссылки на массивы,
а не их содержимое.

</details>

<details>
<summary><b>12. Что такое анаграмма?</b></summary>

Две строки являются анаграммами, если содержат
одинаковые символы в одинаковом количестве.

Например: listen и silent.

Проверить можно через сортировку или HashMap.

</details>

<details>
<summary><b>13. Что делает метод getOrDefault()?</b></summary>

Возвращает значение по ключу или указанное значение
по умолчанию, если ключ отсутствует.

```java
map.getOrDefault("Java", 0);
```

</details>

<details>
<summary><b>14. Что делает метод merge() в HashMap?</b></summary>

Добавляет значение, если ключ отсутствует,
или объединяет новое значение с существующим.

```java
map.merge("Java", 1, Integer::sum);
```

Удобно использовать для подсчёта частоты элементов.

</details>

<details>
<summary><b>15. Как найти первый неповторяющийся символ?</b></summary>

Подсчитать количество каждого символа через
LinkedHashMap и найти первый ключ со значением 1.

Также можно использовать HashMap и два прохода
по исходной строке.

</details>

<details>
<summary><b>16. Какова сложность проверки палиндрома через Two Pointers?</b></summary>

Временная сложность: O(n).

Дополнительная пространственная сложность: O(1).

Не требуется создание перевёрнутой строки.

</details>

## Практическая часть

- Реализация Two Sum.
- Поиск повторяющихся элементов.
- Подсчёт частоты символов.
- Проверка анаграмм.
- Проверка палиндромов.
- Проверка корректности скобок.
- Поиск первого уникального символа.
- Разработка SalesAnalyticsService.

## Вывод

В рамках занятия рассматриваются алгоритмические
подходы, структуры данных и способы оптимизации
программ по времени и памяти.