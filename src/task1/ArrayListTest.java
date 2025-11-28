package task1;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListTest {
    public static void main(String[] args) {
        // Создание ArrayList
        ArrayList<String> countries = new ArrayList<>();

        // Добавление элементов
        countries.add("Россия");
        countries.add("Германия");
        countries.add("Франция");
        countries.add("Италия");
        countries.add(1, "Испания"); // Добавление по индексу

        System.out.println("Исходный список: " + countries);

        // Получение элемента по индексу
        System.out.println("Элемент с индексом 2: " + countries.get(2));

        // Изменение элемента
        countries.set(3, "Португалия");
        System.out.println("После изменения: " + countries);

        // Размер списка
        System.out.println("Размер списка: " + countries.size());

        // Поиск элементов
        System.out.println("Индекс 'Германия': " + countries.indexOf("Германия"));
        System.out.println("Содержит 'Италия': " + countries.contains("Италия"));

        // Сортировка
        Collections.sort(countries);
        System.out.println("После сортировки: " + countries);

        // Удаление элементов
        countries.remove("Франция");
        countries.remove(0);
        System.out.println("После удаления: " + countries);

        // Преобразование в массив
        Object[] array = countries.toArray();
        System.out.print("Массив: ");
        for (Object obj : array) {
            System.out.print(obj + " ");
        }
        System.out.println();

        // Очистка списка
        countries.clear();
        System.out.println("После очистки: " + countries);
        System.out.println("Пустой список: " + countries.isEmpty());

        // Работа с начальной емкостью
        ArrayList<String> cities = new ArrayList<>(5);
        cities.add("Москва");
        cities.add("Санкт-Петербург");
        cities.add("Новосибирск");
        System.out.println("Города: " + cities);
    }
}