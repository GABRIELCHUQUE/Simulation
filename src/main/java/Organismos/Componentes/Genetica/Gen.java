package Organismos.Componentes.Genetica;

public enum Gen {
    /// Genes generales
    MAX_BIOMASS(10,400),
    MIN_BIOMASS(10,70,100),

    MAX_ENERGY(1, 200),
    MAX_HEALTH(1, 200),

    BIOMASS_DENSITY(10,65,10),
    QUOTA_ENERGY(10, 200,100),
    CURATION_FACTOR(0, 10),

    ARMOR(100,8000,100),

    /// Genes de crecimiento
    BIRTH_BIOMASS_RATIO(10,55,100),
    MATURITY(1, 500),
    GROW_FACTOR(10, 200,10),
    OLD_AGE_START(1, 1000),

    /// Genes vegetales
    PHOTO_EFFICIENCY(0, 20),
    LIGHT_RESISTANCE(0, 200),
    RESISTANCE_WATER(0, 100),
    QUOTA_WATER(1, 10),

    /// Genes animales
    VISION_RADIUS(20,300,20),
    MOVEMENT_POINTS(20,100,20),

    REPRODUCTION_COOLDOWN(50,400,10),

    MAX_AWAKE_TIME(2,35),

    DIGESTION_COST(1,5),
    DIGESTION_RATE(1,40,10),
    STOMACH_BIOMASS(10,85,100),

    DIET(1,1000,100),
    JAW_STRENGTH(10,300,10),

    /// Genes de respuesta
    REPRODUCTION_NEED(1,1000),
    DO_NOTHING_NEED(1,1000),
    REACT_TO_P_NEED(1,1000),
    REACT_TO_A_NEED(1,1000);

    private final int min;
    private final int max;
    private final byte divisor;

    Gen(int min, int max) {
        this(min,max,1);
    }

    Gen(int min, int max, int divisor) {
        this.min = min;
        this.max = max;
        this.divisor = (byte) divisor;
    }

    /** Valor mínimo empleado cuando una especie no utiliza un gen de otra familia. */
    public int defaultValue() {
        return min;
    }

    public double normalize(int value) {
        return (double) value / divisor;
    }

    public int clamp(int value) {
        return Math.max(min, Math.min(max, value));
    }
}
