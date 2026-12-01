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

    /// PARÁMETROS ANIMALES
    public static final int REST_AMOUNT = 15;

    public static final double REPRODUCTION_ENERGY_THRESHOLD = 0.75;
    public static final double REPRODUCTION_HEALTH_THRESHOLD = 0.65;


    private Parameters() { }

    public static final class Climate {
        public static final int NIGHT_START = 18;
        public static final int DAWN_END = 9;
        public static final int MORNING_END = 11;
        public static final int NOON_END = 13;
        public static final int AFTERNOON_END = 15;
        public static final double NIGHT_TEMPERATURE_C = 12.0;
        public static final double DAWN_TEMPERATURE_C = 18.0;
        public static final double MORNING_TEMPERATURE_C = 25.0;
        public static final double NOON_TEMPERATURE_C = 32.0;
        public static final double AFTERNOON_TEMPERATURE_C = 31.0;
        public static final double EVENING_TEMPERATURE_C = 22.0;
        private Climate() { }
    }

    public static final class Ecology {
        public static final double PLANT_CAPACITY_PER_LAND_TILE = 0.65;
        public static final double BIOMASS_PER_HERBIVORE = 65.0;
        public static final double LAND_TILES_PER_HERBIVORE = 3.0;
        public static final int MIN_HERBIVORE_PREY_FOR_CARNIVORES = 4;
        public static final int HERBIVORE_PREY_PER_CARNIVORE = 8;
        private Ecology() { }
    }

    public static final class World {
        public static final int MINIMUM_INITIAL_PLANTS = 1;
        public static final int MINIMUM_INITIAL_HERBIVORES = 1;
        public static final int INITIAL_PLANT_LAND_DIVISOR = 3;
        public static final int INITIAL_HERBIVORE_LAND_DIVISOR = 10;
        public static final double INITIAL_PLANT_DENSITY = 0.20;
        public static final double INITIAL_HERBIVORE_DENSITY = 0.02;
        public static final double INITIAL_CARNIVORE_DENSITY = 0.0005;
        public static final int CARNIVORE_START_CAPACITY = 625;
        private World() { }
    }

    public static final class Plant {
        public static final double INITIAL_BIOMASS = 100.0;
        public static final double MAX_BIOMASS = 150.0;
        public static final double BIOMASS_GROWTH = 0.65;
        public static final double SOIL_NUTRIENT_COST = 0.05;
        public static final double ROOT_GROWTH_BUDGET = 2.0;
        public static final double ROOT_BUDGET_DIVISOR = 20.0;
        public static final double LIGHT_TOLERANCE_MULTIPLIER = 1.5;
        public static final double LIGHT_DAMAGE_DIVISOR = 20.0;
        private Plant() { }
    }

    public static final double MUTATION_CHANCE = 0.15;

    public static final class Genetics {

        public static final int MUTATION_MIN = -5;
        public static final int MUTATION_MAX = 5;
        private Genetics() { }
    }

    public static final class Roots {
        public static final int MINIMUM_GROWTH_ENERGY = 1;
        public static final int MAX_ROOT_ENERGY_COST = 10;
        public static final int ROOT_INTEGRITY_PER_ENERGY = 10;
        public static final int HEALTHY_ROOT_INTEGRITY = 100;
        public static final int MIN_ROOT_NETWORK_SIZE_FOR_BRANCH = 3;
        private Roots() { }
    }

    public static final class Social {
        public static final int SOCIAL_RADIUS = 2;
        public static final int TERRITORY_RADIUS = 5;
        public static final int MAX_ENCOUNTERS = 64;
        public static final int MAX_INTRUDERS = 128;
        public static final double LEADER_HEALTH_WEIGHT = 0.1;
        public static final double SOCIAL_INTERACTION_CAP = 2.0;
        public static final double SOCIAL_INTERACTION_PER_MEMBER = 0.35;
        public static final double SOCIAL_STRESS_CAP = 1.0;
        public static final double SOCIAL_STRESS_PER_MEMBER = 0.15;
        private Social() { }
    }

    public static final class Animal {
        public static final double BASAL_HUNGER = 0.65;
        public static final double BASAL_THIRST = 0.5;
        public static final double COLD_THRESHOLD_C = 15.0;
        public static final double HEAT_THRESHOLD_C = 30.0;
        public static final double COMFORT_MIN_C = 18.0;
        public static final double COMFORT_MAX_C = 28.0;
        public static final double EXTREME_COLD_C = 0.0;
        public static final double EXTREME_HEAT_C = 42.0;
        public static final double COLD_STRESS = 1.2;
        public static final double HEAT_STRESS = 1.5;
        public static final double COLD_ENERGY_COST = 0.08;
        public static final double HEAT_THIRST_COST = 0.15;
        public static final double DISEASE_TRANSMISSION_CHANCE = 0.012;
        public static final double GESTATION_LOSS_CHANCE = 0.015;
        public static final double MUTATION_CHANCE = 0.12;
        public static final double PARENT_SOCIAL_INTERACTION = 2.0;
        public static final double PARENT_STRESS_REDUCTION = 1.5;
        public static final double EXTREME_DAMAGE_FACTOR = 0.25;
        public static final double EXTREME_DAMAGE_DIVISOR = 5.0;
        public static final double DISEASE_RECOVERY_PER_TURN = 0.015;
        public static final double FLEE_STRESS_REDUCTION = 8.0;
        public static final double REST_AMOUNT = 15.0;
        public static final double REST_STRESS_REDUCTION = 4.0;
        public static final double REST_INJURY_RECOVERY = 0.15;
        public static final int SOCIAL_NEED_THRESHOLD = 65;
        public static final int DANGER_MEMORY_TURNS = 30;
        public static final int MATING_MIN_AGE = 8;
        public static final int GESTATION_TURNS = 36;
        public static final int REPRODUCTION_COOLDOWN_TURNS = 240;
        public static final double OFFSPRING_INITIAL_ENERGY_FACTOR = 0.45;
        public static final double DISEASE_DAMAGE_FACTOR = 0.015;
        public static final double THIRST_DAMAGE_THRESHOLD = 90.0;
        public static final double HUNGER_DAMAGE_THRESHOLD = 90.0;
        public static final double FATIGUE_DAMAGE_THRESHOLD = 98.0;
        public static final double STRESS_DAMAGE_THRESHOLD = 95.0;
        public static final double THIRST_DAMAGE = 0.9;
        public static final double HUNGER_DAMAGE = 0.7;
        public static final double FATIGUE_DAMAGE = 0.2;
        public static final double STRESS_DAMAGE = 0.1;
        public static final double HEALING_HEALTH_THRESHOLD = 0.45;
        public static final double HEALING_MAX_AMOUNT = 0.35;
        public static final double HEALING_EFFICIENCY = 0.35;
        public static final int PARENTAL_CARE_MAX_AGE = 2;
        public static final double PARENTAL_CARE_ENERGY_THRESHOLD = 1.0;
        public static final double PARENTAL_CARE_MAX_AMOUNT = 0.08;
        public static final int DISEASE_SPREAD_THRESHOLD = 25;
        public static final double DISEASE_INITIAL_SEVERITY = 0.5;
        public static final double REST_RESERVE_RECOVERY = 0.25;
        public static final double REST_DISEASE_RECOVERY = 0.35;
        public static final int SOCIAL_TARGET_RANGE = 2;
        public static final int DANGER_AVOID_RADIUS = 2;
        public static final double WATER_DRINK_AMOUNT = 45.0;
        public static final double REPRODUCTION_MIN_HUNGER = 15.0;
        public static final double REPRODUCTION_MIN_THIRST = 15.0;
        public static final double REPRODUCTION_MAX_FATIGUE = 45.0;
        public static final double MATING_ENERGY_COST_FACTOR = 0.22;
        public static final double GESTATION_ENERGY_COST = 0.035;
        public static final double GESTATION_HUNGER_LIMIT = 85.0;
        public static final double GESTATION_THIRST_LIMIT = 85.0;
        public static final double GESTATION_HEALTH_LIMIT = 0.2;
        public static final int OFFSPRING_MUTATION_MIN = -2;
        public static final int OFFSPRING_MUTATION_MAX = 2;
        public static final double MOVEMENT_NEED_COST_MULTIPLIER = 2.0;
        private Animal() { }
    }
}

