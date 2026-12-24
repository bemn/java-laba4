package ru.otavin.taskclasses.Interfaces;

public interface Filter<T> {
    boolean test(T value);
}