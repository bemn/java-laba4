package ru.otavin.taskclasses.Interfaces;

public interface Function<T, P> {
    P apply(T value);
}