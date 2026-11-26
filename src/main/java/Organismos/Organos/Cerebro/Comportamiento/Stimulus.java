package Organismos.Organos.Cerebro.Comportamiento;

public enum Stimulus {
    NONE,
    HUNGER,
    SLEEPINESS,
    PLANT_NEARBY,
    ANIMAL_NEARBY,
    REPRODUCTION;

    private static int min = 0;
    private static int max = 1000;

    public static int clamp(int value) {
        return Math.max(min, Math.min(max, value));
    }
}
