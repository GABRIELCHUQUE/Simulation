package Mundo.Fisico;

public enum Terrain {
    EARTH(20,false),
    SHALLOW_WATER(1000,true);

    /// Atributos
    private final int humidityLv;
    private final boolean isWater;

    /// Constructor
    Terrain(int humidityLv, boolean isWater) {
        this.humidityLv = humidityLv;
        this.isWater = isWater;
    }

    /// Getter
    public int getHumidityLv() {
        return humidityLv;
    }

    public boolean isWater() {
        return isWater;
    }
}
