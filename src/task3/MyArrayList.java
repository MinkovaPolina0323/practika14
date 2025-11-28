package task3;

import java.util.Arrays;
import java.util.Iterator;

public class MyArrayList<E> implements Iterable<E> {
    private static final int DEFAULT_CAPACITY = 10;
    private Object[] elements;
    private int size;

    public MyArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public MyArrayList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }

    // Добавление элемента в конец
    public void add(E element) {
        ensureCapacity(size + 1);
        elements[size++] = element;
    }

    // Добавление элемента по индексу
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        ensureCapacity(size + 1);
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = element;
        size++;
    }

    // Получение элемента по индексу
    @SuppressWarnings("unchecked")
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (E) elements[index];
    }

    // Установка элемента по индексу
    @SuppressWarnings("unchecked")
    public E set(int index, E element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        E oldValue = (E) elements[index];
        elements[index] = element;
        return oldValue;
    }

    // Удаление элемента по индексу
    @SuppressWarnings("unchecked")
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        E removedElement = (E) elements[index];
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        elements[--size] = null;
        return removedElement;
    }

    // Удаление элемента по значению
    public boolean remove(Object obj) {
        for (int i = 0; i < size; i++) {
            if (obj.equals(elements[i])) {
                remove(i);
                return true;
            }
        }
        return false;
    }

    // Размер коллекции
    public int size() {
        return size;
    }

    // Проверка на пустоту
    public boolean isEmpty() {
        return size == 0;
    }

    // Проверка наличия элемента
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    // Поиск индекса элемента
    public int indexOf(Object obj) {
        for (int i = 0; i < size; i++) {
            if (obj.equals(elements[i])) {
                return i;
            }
        }
        return -1;
    }

    // Очистка коллекции
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }

    // Преобразование в массив
    public Object[] toArray() {
        return Arrays.copyOf(elements, size);
    }

    // Обеспечение емкости
    private void ensureCapacity(int minCapacity) {
        if (minCapacity > elements.length) {
            int newCapacity = elements.length * 2;
            if (newCapacity < minCapacity) {
                newCapacity = minCapacity;
            }
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }

    // Итератор
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }

            @SuppressWarnings("unchecked")
            @Override
            public E next() {
                return (E) elements[currentIndex++];
            }
        };
    }

    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }
}

// Тестовый класс
class MyArrayListTest {
    public static void main(String[] args) {
        MyArrayList<String> myList = new MyArrayList<>();

        // Добавление элементов
        myList.add("Яблоко");
        myList.add("Банан");
        myList.add("Апельсин");
        myList.add(1, "Груша");

        System.out.println("Список после добавления: " + myList);
        System.out.println("Размер: " + myList.size());

        // Получение элементов
        System.out.println("Элемент с индексом 2: " + myList.get(2));

        // Изменение элемента
        myList.set(0, "Вишня");
        System.out.println("После изменения: " + myList);

        // Поиск элементов
        System.out.println("Индекс 'Банан': " + myList.indexOf("Банан"));
        System.out.println("Содержит 'Апельсин': " + myList.contains("Апельсин"));

        // Итерация
        System.out.print("Итерация: ");
        for (String fruit : myList) {
            System.out.print(fruit + " ");
        }
        System.out.println();

        // Удаление
        myList.remove(2);
        myList.remove("Вишня");
        System.out.println("После удаления: " + myList);

        // Преобразование в массив
        Object[] array = myList.toArray();
        System.out.print("Массив: ");
        for (Object obj : array) {
            System.out.print(obj + " ");
        }
        System.out.println();

        // Очистка
        myList.clear();
        System.out.println("После очистки: " + myList);
        System.out.println("Пустой: " + myList.isEmpty());

        // Тестирование с начальной емкостью
        MyArrayList<Integer> numbers = new MyArrayList<>(3);
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40); // Должно произойти расширение
        System.out.println("Числа: " + numbers);
    }
}