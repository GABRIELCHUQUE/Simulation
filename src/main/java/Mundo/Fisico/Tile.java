package Mundo.Fisico;

import Estructuras.Generales.GraphNode;
import Organismos.Plant;

public class Tile {
    /// Atributos
    private final int row;
    private final int col;

    private Terrain typeofTerrain;
    private double humidityLv;
    private GraphNode subsoil;
    private Plant soil;
    private Object surface;

    /// Constructor
    public Tile(Terrain typeofTerrain, int row, int col) {
        this.row = row;
        this.col = col;
        this.typeofTerrain = typeofTerrain;
        this.humidityLv = typeofTerrain.getHumidityLv();
        this.subsoil = null;
        this.surface = null;
    }

    /// Métodos
    public String contentView() {
        String aux = "";

        if (surface != null) aux = surface.toString();
        if (aux.isEmpty() && soil != null) aux = soil.toString();

        return String.format("[%s]", aux);
    }

    /// Getters
    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Terrain getTypeofTerrain() {
        return typeofTerrain;
    }

    public double getHumidityLv() {
        return humidityLv;
    }

    public GraphNode getSubsoil() {
        return subsoil;
    }

    public Plant getSoil() {
        return soil;
    }

    public Object getSurface() {
        return surface;
    }

    /// Setters
    public void setTypeofTerrain(Terrain typeofTerrain) {
        if (typeofTerrain == null) {
            throw new IllegalArgumentException("El terreno no puede ser null");
        }
        this.typeofTerrain = typeofTerrain;
        double maximumHumidity = typeofTerrain.isWater() ? 1000.0 : 100.0;
        this.humidityLv = Math.min(this.humidityLv, maximumHumidity);
    }

    public void setHumidityLv(double humidityLv) {
        double maximumHumidity = typeofTerrain != null && typeofTerrain.isWater() ? 1000.0 : 100.0;
        this.humidityLv = Math.max(0.0, Math.min(maximumHumidity, humidityLv));
    }

    public void setSubsoil(GraphNode subsoil) {
        this.subsoil = subsoil;
    }

    public void setSoil(Plant soil) {
        this.soil = soil;
    }

    public void setSurface(Object surface) {
        this.surface = surface;
    }

}
