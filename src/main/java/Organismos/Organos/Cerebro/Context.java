package Organismos.Organos.Cerebro;

import Mundo.Fisico.Tile;

import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;

import java.util.HashSet;
import java.util.Set;

/** Información local que el animal puede utilizar durante una decisión. */
public final class Context {
    /// Atributos
    private Tile[] area;
    private Set<Lifeform> lifeforms;

    /// Constructor
    public Context() {
        this.area = null;
        this.lifeforms = new HashSet<>();
    }

    /// Métodos
    public boolean animalSeen() {
        for (Lifeform l: lifeforms) {
            if (l instanceof Animal) return true;
        } return false;
    }

    public boolean plantSeen() {
        for (Lifeform l: lifeforms) {
            if (l instanceof Plant) return true;
        } return false;
    }

    /// Getter
    public Tile[] getArea() {
        return area;
    }

    /// Setter
    public void setArea(Tile[] area) {
        this.area = area;
    }

    public void setLifeforms(Set<Lifeform> lifeforms) {
        this.lifeforms = lifeforms;
    }
}
