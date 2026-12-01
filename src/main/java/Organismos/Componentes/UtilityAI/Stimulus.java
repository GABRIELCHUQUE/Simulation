package Organismos.Componentes.UtilityAI;

public enum Stimulus {
    /// Estado interno
    HUNGER,
    SLEEPINESS,
    REPRODUCTION,

    /// Estado externo
    NO_REACTION,
    PLANT_NEARBY,
    ANIMAL_NEARBY,
    THREAT_NEARBY;

    private static final int min = 0;
    private static final int max = 1000;

    public static int clamp(int value) {
        return Math.max(min, Math.min(max, value));
    }
}
