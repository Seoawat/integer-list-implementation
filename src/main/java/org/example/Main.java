package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ТЕСТ РАБОТЫ SimpleIntegerList ===\n");

        // Шаг 1: Создание списка
        System.out.println("Шаг 1: Создание списка с начальным размером 5");
        SimpleIntegerList list = new SimpleIntegerList(5);
        System.out.println("Создан пустой список. Размер: " + list.size() + ", isEmpty: " + list.isEmpty() + "\n");

        // Шаг 2: Добавление элементов в конец (add(Integer item))
        System.out.println("Шаг 2: Добавление элементов в конец через add(Integer item)");
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20); // дубликат для теста indexOf/lastIndexOf
        list.add(40);
        System.out.println("Список после добавления: " + printList(list));
        System.out.println("Размер: " + list.size() + "\n");

        // Шаг 3: Добавление по индексу (add(int index, Integer item))
        System.out.println("Шаг 3: Вставка числа 15 по индексу 1");
        list.add(1, 15);
        System.out.println("Список после вставки: " + printList(list) + "\n");

        // Шаг 4: Получение элемента (get(int index))
        System.out.println("Шаг 4: Получение элемента по индексу 2");
        System.out.println("Элемент по индексу 2: " + list.get(2) + "\n");

        // Шаг 5: Замена элемента (set(int index, Integer item))
        System.out.println("Шаг 5: Замена элемента по индексу 3 (было 20) на 25");
        Integer old = list.set(3, 25);
        System.out.println("Старое значение: " + old);
        System.out.println("Список после замены: " + printList(list) + "\n");

        // Шаг 6: Поиск первого и последнего вхождения (indexOf, lastIndexOf)
        System.out.println("Шаг 6: Поиск вхождений числа 20");
        System.out.println("Первое вхождение 20: " + list.indexOf(20));
        System.out.println("Последнее вхождение 20: " + list.lastIndexOf(20) + "\n");

        // Шаг 7: Проверка наличия (contains)
        System.out.println("Шаг 7: Проверка наличия чисел");
        System.out.println("Содержит 25? " + list.contains(25));
        System.out.println("Содержит 99? " + list.contains(99) + "\n");

        // Шаг 8: Удаление по значению (remove(Integer item))
        System.out.println("Шаг 8: Удаление первого вхождения числа 20");
        Integer removedValue = list.remove(20);
        System.out.println("Удалено значение: " + removedValue);
        System.out.println("Список после удаления: " + printList(list) + "\n");

        // Шаг 9: Удаление по индексу (remove(int index))
        System.out.println("Шаг 9: Удаление элемента по индексу 0");
        Integer removedByIndex = list.remove(0);
        System.out.println("Удалено значение: " + removedByIndex);
        System.out.println("Список после удаления: " + printList(list) + "\n");

        // Шаг 10: Сортировка (sort)
        System.out.println("Шаг 10: Сортировка списка");
        list.sort();
        System.out.println("Отсортированный список: " + printList(list) + "\n");

        // Шаг 11: Бинарный поиск (binarySearch) — работает только после сортировки!
        System.out.println("Шаг 11: Бинарный поиск в отсортированном списке");
        System.out.println("Индекс числа 25: " + list.binarySearch(25));
        System.out.println("Индекс числа 99 (отсутствует): " + list.binarySearch(99) + "\n");

        // Шаг 12: Преобразование в массив (toArray)
        System.out.println("Шаг 12: Преобразование списка в массив");
        Integer[] array = list.toArray();
        System.out.print("Массив: [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) System.out.print(", ");
        }
        System.out.println("]\n");

        // Шаг 13: Создание второго списка для сравнения (equals)
        System.out.println("Шаг 13: Создание копии списка и сравнение через equals");
        SimpleIntegerList list2 = new SimpleIntegerList();
        for (Integer num : list.toArray()) {
            list2.add(num);
        }
        System.out.println("Список 1: " + printList(list));
        System.out.println("Список 2 (копия): " + printList(list2));
        System.out.println("Списки равны? " + list.equals(list2));

        // Изменяем второй список
        list2.add(100);
        System.out.println("Список 2 после добавления 100: " + printList(list2));
        System.out.println("Списки равны после изменения? " + list.equals(list2) + "\n");

        // Шаг 14: Очистка списка (clear)
        System.out.println("Шаг 14: Очистка списка");
        list.clear();
        System.out.println("Список после clear(). Размер: " + list.size() + ", isEmpty: " + list.isEmpty() + "\n");

        // Шаг 15: Проверка расширения массива (grow)
        System.out.println("Шаг 15: Добавление 15 элементов (проверка автоматического расширения)");
        SimpleIntegerList bigList = new SimpleIntegerList(10);
        for (int i = 1; i <= 15; i++) {
            bigList.add(i * 10);
        }
        System.out.println("Список после 15 добавлений: " + printList(bigList));
        System.out.println("Финальный размер: " + bigList.size() + "\n");

        System.out.println("=== ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ ===");
    }

    // Вспомогательный метод для красивого вывода списка
    private static String printList(IntegerList list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}