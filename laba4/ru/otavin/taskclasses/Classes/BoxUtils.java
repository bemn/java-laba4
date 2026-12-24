package ru.otavin.taskclasses.Classes;

public class BoxUtils {

    @SafeVarargs
    public static double findMax(Box<? extends Number>... boxes) {
        double max = -999999999;
        boolean found = false;

        for (Box<? extends Number> box : boxes) {
            if (!box.isEmpty()) {
                double value = box.peek().doubleValue();

                if (found == false || value > max) {
                    max = value;
                    found = true;
                }
            }
        }

        if (found == false) {
            throw new IllegalArgumentException("Все коробки пустые.");
        }

        return max;
    }
}