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
        this.typeofTerrain = typeofTerrain;
    }

    public void setHumidityLv(double humidityLv) {
        this.humidityLv = Math.max(0,humidityLv);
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

    /// Gestión de raices

    /** Registra una estructura subterránea tipada sin permitir reemplazos accidentales. */
    /*
    public void setUnderground(GraphNode underground) {
        if (underground == null)
            throw new IllegalArgumentException("Use clearUnderground(expected) para retirar una estructura");
        if (typeofTerrain != Terrain.EARTH)
            throw new IllegalStateException("No se pueden colocar estructuras subterráneas bajo el agua");
        if (this.undersoil != null && this.undersoil != underground)
            throw new IllegalStateException("La casilla ya contiene una estructura subterránea");
        this.undersoil = underground;
    }

     */

    /** Retira únicamente la estructura esperada; evita borrar accidentalmente otra raíz. */
    /*
    public boolean clearUnderground(GraphNode expected) {
        if (expected == null || undersoil != expected) return false;
        undersoil = null;
        return true;
    }
    */


    /*
    public void setTypeofTerrain(Terrain typeofTerrain) {
        if (typeofTerrain == null) throw new IllegalArgumentException("El terreno no puede ser null");
        if (typeofTerrain == Terrain.SHALLOW_WATER && (surface != null || undersoil != null))
            throw new IllegalStateException("No se puede convertir en agua una casilla con organismos o estructuras");
        this.typeofTerrain = typeofTerrain;
        this.humidityLv = new Humidity(typeofTerrain == Terrain.SHALLOW_WATER
                ? typeofTerrain.getHumidityLv() : Math.min(100, this.humidityLv.percentage()));
        if (typeofTerrain == Terrain.SHALLOW_WATER) soilNutrients = new NutrientAmount(0.0);
        else if (soilNutrients.amount() == 0.0) soilNutrients = new NutrientAmount(100.0);
    }*/
}
