package Algoritmos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

public class Randomizer {
    public static final Random RANDOM = new Random();

    private Randomizer() { }

    public static <T> T choose(Set<T> set) {
        return set == null ? null : choose(new ArrayList<>(set));
    }

    public static <T> T choose(List<T> list) {
        if (list == null || list.isEmpty()) return null;
        return list.get(RANDOM.nextInt(list.size()));
    }

    public static Object choose(Object[] array) {
        if (array == null || array.length == 0) return null;
        return array[RANDOM.nextInt(array.length)];
    }

    public static boolean probability(int p) {
        return probability(p / 100.0);
    }

    public static boolean probability(double p) {
        if (p <= 0) return false;
        if (p >= 1) return true;
        double n = Math.random();
        return n <= p;
    }

    public static int nextInt(int n) {
        return RANDOM.nextInt(n);
    }

    public static int randomRange(int min, int max) {
        return  (int) (Math.random() * (max - min + 1)) + min;
    }

    @SafeVarargs
    public static <T> T randomOf(T... values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("La lista no puede estar vacía");
        }

        return values[ThreadLocalRandom.current().nextInt(values.length)];
    }
}
