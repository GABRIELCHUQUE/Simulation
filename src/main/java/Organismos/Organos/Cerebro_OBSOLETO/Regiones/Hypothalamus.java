package Organismos.Organos.Cerebro_OBSOLETO.Regiones;

/**Región del cerebro encargada de las necesidades del animal.*/
public final class Hypothalamus {
    /// Estatico
    private static final int MAX = 1000;
    private static final int MIN = 0;

    /// Atributos
    private int hunger;
    private int sleepiness;

    /// Constructor
    public Hypothalamus() {
        this.hunger = MIN;
        this.sleepiness = MIN;
    }

    /// Métodos de satisfacción
    public void updateHunger(double energy, int maxEnergy, double stomachCapacity) {
        double energyHunger = Math.pow(1.0 - normalize(energy,
                maxEnergy),2);

        double stomachHunger = Math.pow(1.0 - Math.min(1.0,
                Math.max(0, stomachCapacity)),2);

        hunger = (int) Math.round(MAX * (energyHunger + stomachHunger));
    }

    public void updateSleep(int awakeTime, int maxAwakeTime) {
        double ratio = normalize(awakeTime,maxAwakeTime);
        sleepiness = (int) Math.round(MAX * Math.pow(ratio, 3));
    }

    /// Getter
    public int getHunger() {
        return hunger;
    }

    public int getSleep() {
        return sleepiness;
    }

    /// Otros
    private double normalize(double value, int maxValue) {
        return Math.max(0.0, Math.min(1.0, value / maxValue));
    }

    public void updateThirst(double hydration, int maxHydration) {
        /*
        double ratio = normalize(hydration,maxHydration);
        thirst = (int) Math.round(MAX * Math.pow(1.0 - ratio, 2));

         */
    }
}
