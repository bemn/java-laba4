package ru.otavin.taskclasses.Classes;

import ru.otavin.taskclasses.Interfaces.Comparable;

public class Box<T> implements Comparable<Box<?>> {
    private T object;

    @Override
    public String toString() {
        return "коробка: " + object;
    }

    public void put(T object) {
        if (this.object != null)
            throw new RuntimeException("Коробка занята!");
        this.object = object;
    }

    public T get() {
        T result = object;
        object = null;
        return result;
    }

    public T peek() {
        return object;
    }

    public boolean isEmpty() {
        return object == null;
    }

    @Override
    public int Compare(Box<?> box) {
        Object a = object;
        Object b = box.object;

        double x = a instanceof Number ? ((Number) a).doubleValue() : a.toString().length();
        double y = b instanceof Number ? ((Number) b).doubleValue() : b.toString().length();

        return x > y ? 1 : x < y ? -1 : 0;
    }
}