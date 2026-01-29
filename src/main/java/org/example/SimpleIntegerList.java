package org.example;

import java.util.Arrays;

// Класс реализует интерфейс IntegerList — значит, обязан иметь все методы из этого интерфейса
public class SimpleIntegerList implements IntegerList {

    // Внутренний массив для хранения чисел — "коробка" фиксированного размера
    private Integer[] data;
    // Текущее количество элементов в списке (не путать с длиной массива!)
    private int size;

    // Конструктор с указанием начального размера массива
    public SimpleIntegerList(int initialCapacity) {
        // Проверяем, что размер не отрицательный
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Начальный размер не может быть отрицательным");
        }
        // Создаём массив указанного размера
        this.data = new Integer[initialCapacity];
        // Изначально список пустой
        this.size = 0;
    }

    // Конструктор по умолчанию — создаёт список на 10 элементов
    public SimpleIntegerList() {
        // Вызываем другой конструктор с параметром 10
        this(10);
    }

    // Добавляет число в конец списка
    @Override
    public Integer add(Integer item) {
        // Проверяем, что число не null
        if (item == null) {
            throw new IllegalArgumentException("Число не может быть null");
        }
        // Убеждаемся, что в массиве есть место для нового элемента
        ensureCapacity();
        // Кладём число в первую свободную ячейку
        data[size] = item;
        // Увеличиваем счётчик элементов
        size++;
        // Возвращаем добавленное число
        return item;
    }

    // Вставляет число по указанному индексу
    @Override
    public Integer add(int index, Integer item) {
        // Проверяем, что число не null
        if (item == null) {
            throw new IllegalArgumentException("Число не может быть null");
        }
        // Проверяем корректность индекса: должен быть от 0 до size включительно
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона [0, " + size + "]");
        }
        // Убеждаемся, что есть место в массиве
        ensureCapacity();
        // Сдвигаем элементы справа от индекса на одну позицию вправо
        System.arraycopy(data, index, data, index + 1, size - index);
        // Вставляем новое число на освободившееся место
        data[index] = item;
        // Увеличиваем счётчик элементов
        size++;
        // Возвращаем добавленное число
        return item;
    }

    // Заменяет число по индексу на новое
    @Override
    public Integer set(int index, Integer item) {
        // Проверяем, что число не null
        if (item == null) {
            throw new IllegalArgumentException("Число не может быть null");
        }
        // Проверяем корректность индекса: должен быть от 0 до size-1
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона [0, " + (size - 1) + "]");
        }
        // Сохраняем старое значение для возврата
        Integer old = data[index];
        // Заменяем значение в массиве
        data[index] = item;
        // Возвращаем старое значение
        return old;
    }

    // Удаляет первое вхождение числа из списка
    @Override
    public Integer remove(Integer item) {
        // Проверяем, что число не null
        if (item == null) {
            throw new IllegalArgumentException("Число не может быть null");
        }
        // Ищем индекс числа в списке
        int index = indexOf(item);
        // Если число не найдено, бросаем исключение
        if (index == -1) {
            throw new IllegalArgumentException("Число " + item + " не найдено");
        }
        // Удаляем число по найденному индексу
        return remove(index);
    }

    // Удаляет число по индексу
    @Override
    public Integer remove(int index) {
        // Проверяем корректность индекса
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона [0, " + (size - 1) + "]");
        }
        // Сохраняем удаляемое значение
        Integer removed = data[index];
        // Сдвигаем элементы слева от индекса на одну позицию влево
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        // Обнуляем последнюю ячейку (избегаем утечки памяти)
        data[size - 1] = null;
        // Уменьшаем счётчик элементов
        size--;
        // Возвращаем удалённое значение
        return removed;
    }

    // Проверяет, содержится ли число в списке
    @Override
    public boolean contains(Integer item) {
        // Проверяем, что число не null
        if (item == null) {
            throw new IllegalArgumentException("Число не может быть null");
        }
        // Создаём копию данных для сортировки (не трогаем оригинал)
        Integer[] sorted = Arrays.copyOf(toArray(), size);
        // Сортируем копию
        Arrays.sort(sorted);
        // Ищем число бинарным поиском в отсортированном массиве
        return binarySearchInArray(sorted, item) >= 0;
    }

    // Ищет первое вхождение числа (линейный поиск с начала)
    @Override
    public int indexOf(Integer item) {
        // Проверяем, что число не null
        if (item == null) {
            throw new IllegalArgumentException("Число не может быть null");
        }
        // Перебираем все элементы от начала до конца
        for (int i = 0; i < size; i++) {
            // Сравниваем значения (используем equals для объектов)
            if (item.equals(data[i])) {
                // Возвращаем индекс при первом совпадении
                return i;
            }
        }
        // Если не найдено, возвращаем -1
        return -1;
    }

    // Ищет последнее вхождение числа (линейный поиск с конца)
    @Override
    public int lastIndexOf(Integer item) {
        // Проверяем, что число не null
        if (item == null) {
            throw new IllegalArgumentException("Число не может быть null");
        }
        // Перебираем все элементы от конца к началу
        for (int i = size - 1; i >= 0; i--) {
            // Сравниваем значения
            if (item.equals(data[i])) {
                // Возвращаем индекс при первом совпадении (с конца)
                return i;
            }
        }
        // Если не найдено, возвращаем -1
        return -1;
    }

    // Возвращает число по индексу
    @Override
    public Integer get(int index) {
        // Проверяем корректность индекса
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона [0, " + (size - 1) + "]");
        }
        // Возвращаем значение из массива
        return data[index];
    }

    // Сравнивает текущий список с другим объектом по содержимому
    // Важно: сигнатура именно такая — принимает Object, а не IntegerList
    @Override
    public boolean equals(Object obj) {
        // Если ссылки одинаковые — объекты равны
        if (this == obj) return true;
        // Если передан null или объект другого класса — не равны
        if (obj == null || getClass() != obj.getClass()) return false;
        // Приводим к типу SimpleIntegerList
        SimpleIntegerList other = (SimpleIntegerList) obj;
        // Если размеры разные — списки не равны
        if (this.size != other.size) return false;
        // Поэлементно сравниваем содержимое
        for (int i = 0; i < size; i++) {
            // Если элементы не равны — списки не равны
            if (!data[i].equals(other.data[i])) return false;
        }
        // Все элементы совпали — списки равны
        return true;
    }

    // Возвращает количество элементов в списке
    @Override
    public int size() {
        return size;
    }

    // Проверяет, пуст ли список
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    // Удаляет все элементы из списка
    @Override
    public void clear() {
        // Обнуляем все ячейки с данными
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        // Сбрасываем счётчик элементов
        size = 0;
    }

    // Возвращает новый массив со всеми элементами списка
    @Override
    public Integer[] toArray() {
        // Создаём копию только заполненной части массива
        return Arrays.copyOf(data, size);
    }

    // Сортирует список по возрастанию с помощью быстрой сортировки
    @Override
    public void sort() {
        // Если элементов меньше двух — сортировать нечего
        if (size <= 1) return;
        // Запускаем рекурсивную быструю сортировку для всего списка
        quickSort(0, size - 1);
    }

    // Рекурсивный метод быстрой сортировки для участка [low, high]
    private void quickSort(int low, int high) {
        // Если есть хотя бы два элемента для сортировки
        if (low < high) {
            // Разделяем участок и получаем позицию опорного элемента
            int pivotIndex = partition(low, high);
            // Рекурсивно сортируем левую часть
            quickSort(low, pivotIndex - 1);
            // Рекурсивно сортируем правую часть
            quickSort(pivotIndex + 1, high);
        }
    }

    // Разделяет участок относительно опорного элемента (последний в участке)
    private int partition(int low, int high) {
        // Выбираем последний элемент как опорный
        Integer pivot = data[high];
        // i указывает на последний элемент <= pivot
        int i = low - 1;
        // Проходим по всем элементам кроме опорного
        for (int j = low; j < high; j++) {
            // Сравниваем элементы через compareTo (правильно для объектов!)
            if (data[j].compareTo(pivot) <= 0) {
                // Увеличиваем указатель для элементов <= pivot
                i++;
                // Меняем местами текущий элемент и элемент после "зоны маленьких"
                swap(i, j);
            }
        }
        // Ставим опорный элемент между двумя частями
        swap(i + 1, high);
        // Возвращаем его новую позицию
        return i + 1;
    }

    // Меняет местами два элемента в массиве
    private void swap(int i, int j) {
        // Сохраняем значение первого элемента
        Integer temp = data[i];
        // Копируем второй элемент на место первого
        data[i] = data[j];
        // Копируем сохранённое значение на место второго
        data[j] = temp;
    }

    // Бинарный поиск числа в отсортированном списке
    @Override
    public int binarySearch(Integer key) {
        // Проверяем, что ключ не null
        if (key == null) {
            throw new IllegalArgumentException("Ключ не может быть null");
        }
        // Левая граница поиска
        int low = 0;
        // Правая граница поиска
        int high = size - 1;
        // Пока есть элементы для проверки
        while (low <= high) {
            // Находим середину без риска переполнения
            int mid = (low + high) >>> 1;
            // Берём элемент в середине
            Integer midVal = data[mid];
            // Сравниваем с ключом
            int cmp = midVal.compareTo(key);
            // Если ключ больше — ищем справа
            if (cmp < 0) {
                low = mid + 1;
            }
            // Если ключ меньше — ищем слева
            else if (cmp > 0) {
                high = mid - 1;
            }
            // Если равны — нашли
            else {
                return mid;
            }
        }
        // Не найдено
        return -1;
    }

    // Вспомогательный метод: бинарный поиск в любом отсортированном массиве
    private int binarySearchInArray(Integer[] arr, Integer key) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            Integer midVal = arr[mid];
            int cmp = midVal.compareTo(key);
            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    // Проверяет, достаточно ли места в массиве, и расширяет его при необходимости
    private void ensureCapacity() {
        // Если массив заполнен полностью
        if (size == data.length) {
            // Расширяем массив
            grow();
        }
    }

    // Расширяет массив в 1.5 раза (стандартное поведение ArrayList)
    private void grow() {
        // Текущий размер массива
        int oldCapacity = data.length;
        // Новый размер = старый + половина старого (умножение на 1.5)
        int newCapacity = oldCapacity + (oldCapacity >> 1);
        // Защита от переполнения
        if (newCapacity <= 0) {
            newCapacity = Integer.MAX_VALUE;
        }
        // Создаём новый массив большего размера и копируем данные
        data = Arrays.copyOf(data, newCapacity);
    }
}