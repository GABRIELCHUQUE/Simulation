package Organismos.Organos.Cerebro_OBSOLETO.Regiones;

public final class Adaptation {
    /// Atributos
    private int successfulFeeding;
    private int failedFeeding;
    private int dangerEvents;

    /// Constructor
    public Adaptation() {
        this.successfulFeeding = 0;
        this.failedFeeding = 0;
        this.dangerEvents = 0;
    }

    /// Métodos
    public boolean recordFood(boolean success) {
        if (success) successfulFeeding++;
        else failedFeeding++;
        return success;
    }

    public void recordDanger() {
        dangerEvents++;
    }

    public double feedSelfConfidence() {
        int value = successfulFeeding + failedFeeding;
        return value == 0 ? 0.5 : (double) successfulFeeding / value;
    }

    /** Aclimatación lenta y reversible según exposición ambiental.
    public void updateTemperature(double temperatureC) {
        if (temperatureC < 15) {
            coldAcclimation = Math.min(0.35, coldAcclimation + .002);
            heatAcclimation = Math.max(0, heatAcclimation - .0003);
        } else if (temperatureC > 30) {
            heatAcclimation = Math.min(0.35, heatAcclimation + .002);
            coldAcclimation = Math.max(0, coldAcclimation - .0003);
        } else {
            coldAcclimation = Math.max(0, coldAcclimation - .0005);
            heatAcclimation = Math.max(0, heatAcclimation - .0005);
        }
    }
     */

    /// Getters
    public int getDangerEvents() {
        return dangerEvents;
    }
}

