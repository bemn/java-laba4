package ru.otavin.taskclasses.Classes;

import java.util.*;
import ru.otavin.taskclasses.Interfaces.*;

public class ListUtils {
    public static <T, P> List<P> map(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();

        for (T item : list) {
            result.add(function.apply(item));
        }

        return result;
    }

    public static <T> List<T> filter(List<T> list, Filter<T> filter) {
        List<T> result = new ArrayList<>();

        for (T item : list) {
            if (filter.test(item)) {
                result.add(item);
            }
        }

        return result;
    }

    public static <T> T reduce(List<T> list, Reducer<T> reducer, T initial) {
        T result = initial;

        for (T item : list) {
            result = reducer.apply(result, item);
        }

        return result;
    }

    public static <T, P> P collect(List<T> list, Creator<P> creator, Adder<T, P> adder) {
        P result = creator.create();

        for (T item : list) {
            adder.add(result, item);
        }

        return result;
    }
}