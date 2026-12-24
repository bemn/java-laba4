package ru.otavin.taskclasses.Interfaces;

public interface Reducer<T> {
    T apply(T a, T b);
}