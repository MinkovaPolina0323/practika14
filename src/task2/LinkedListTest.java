package task2;

import java.util.LinkedList;

public class LinkedListTest {
    public static void main(String[] args) {
        // Создание LinkedList
        LinkedList<String> cities = new LinkedList<>();

        // Добавление элементов различными способами
        cities.add("Москва");
        cities.addFirst("Берлин");    // В начало
        cities.addLast("Париж");      // В конец
        cities.add(1, "Лондон");      // По индексу

        System.out.println("Исходный список: " + cities);

        // Получение элементов
        System.out.println("Первый элемент: " + cities.getFirst());
        System.out.println("Последний элемент: " + cities.getLast());
        System.out.println("Элемент с индексом 2: " + cities.get(2));

        // Альтернативные методы получения
        System.out.println("Первый элемент (peek): " + cities.peekFirst());
        System.out.println("Последний элемент (peek): " + cities.peekLast());

        // Изменение элемента
        cities.set(2, "Мадрид");
        System.out.println("После изменения: " + cities);

        // Размер списка
        System.out.println("Размер списка: " + cities.size());

        // Проверка на наличие элемента
        System.out.println("Содержит 'Берлин': " + cities.contains("Берлин"));

        // Удаление элементов различными способами
        cities.remove("Берлин");           // По значению
        cities.removeFirst();               // Первый элемент
        cities.removeLast();                // Последний элемент

        System.out.println("После удалений: " + cities);

        // Альтернативные методы удаления
        cities.add("Рим");
        cities.add("Афины");
        System.out.println("Добавили элементы: " + cities);

        System.out.println("Удаленный первый (poll): " + cities.pollFirst());
        System.out.println("Удаленный последний (poll): " + cities.pollLast());

        System.out.println("Финальный список: " + cities);

        // Работа с пользовательскими объектами
        LinkedList<Student> students = new LinkedList<>();
        students.add(new Student("Анна", 20));
        students.addFirst(new Student("Иван", 22));
        students.addLast(new Student("Мария", 19));

        System.out.println("\nСписок студентов:");
        for (Student student : students) {
            System.out.println(student);
        }

        // Удаление студента
        students.remove(1);
        System.out.println("После удаления второго студента: " + students);
    }
}

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}