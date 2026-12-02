package Mundo.Configuracion;

/** Parámetros de simulación centralizados. Los valores conservan el balance existente. */
public final class Parameters {
    /// PARÁMETROS AMBIENTALES
    public static final byte PRECIPITATION_CHANCE = 15;
    public static final int RAIN_HUMIDITY_GAIN = 10;
    public static final double EVAPORATION_DIVISOR = 80.0;

    /// CICLO DIA Y NOCHE
    public static final int HOURS_PER_DAY = 24;
    public static final int FULL_LIGHT = 120;
    public static final int NORMAL_LIGHT = 100;

    /// GENERACIÓN DE MUNDO
    public static final int WATER_TILES_DIVISOR = 30;

    public static final int MINIMUM_INITIAL_PLANTS = 1;
    public static final int MINIMUM_INITIAL_HERBIVORES = 1;
    public static final int INITIAL_PLANT_LAND_DIVISOR = 3;
    public static final int INITIAL_HERBIVORE_LAND_DIVISOR = 10;
    public static final double INITIAL_PLANT_DENSITY = 0.20;
    public static final double INITIAL_HERBIVORE_DENSITY = 0.02;

    public static final int CARNIVORE_START_CAPACITY = 625;

    /// PARÁMETROS DE LOS ORGANISMOS
    public static final double MUTATION_CHANCE = 0.15;

    /// PARÁMETROS ANIMALES
    public static final int REST_AMOUNT = 15;

    public static final double REPRODUCTION_ENERGY_THRESHOLD = 0.75;
    public static final double REPRODUCTION_HEALTH_THRESHOLD = 0.65;
    public static final double OFFSPRING_INITIAL_ENERGY_FACTOR = 0.45;
    public static final double MATING_ENERGY_COST_FACTOR = 0.22;

    /// ECOLOGÍA
    public static final int HERBIVORE_PREY_PER_CARNIVORE = 8;
    public static final int MIN_HERBIVORE_PREY_FOR_CARNIVORES = 4;
}

