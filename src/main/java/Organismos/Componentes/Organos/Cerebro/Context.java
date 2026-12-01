package Organismos.Componentes.Organos.Cerebro;

import Mundo.Fisico.Tile;

import Organismos.Animal;
import Organismos.Componentes.UtilityAI.StimulusContext;
import Organismos.Lifeform;
import Organismos.Plant;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/** Información local que el animal puede utilizar durante una decisión. */
public final class Context implements StimulusContext {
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
        for (Lifeform lifeform : lifeforms) {
            if (lifeform instanceof Animal animal && !animal.isDead()) {
                return true;
            }
        } return false;
    }

    @Override
    public int nearestPredatorDistance(Animal observer) {
        if (observer == null || observer.isCarnivore()) return Integer.MAX_VALUE;
        Tile origin = observer.getCurrentTile();
        if (origin == null) return Integer.MAX_VALUE;

        int best = Integer.MAX_VALUE;
        for (Lifeform lifeform : lifeforms) {
            if (lifeform instanceof Animal animal && animal != observer
                    && animal.isCarnivore() && !animal.isDead()) {
                Tile predatorTile = animal.getCurrentTile();
                if (predatorTile == null) continue;
                int distance = Math.max(Math.abs(origin.getRow() - predatorTile.getRow()),
                        Math.abs(origin.getCol() - predatorTile.getCol()));
                best = Math.min(best, distance);
            }
        }
        return best;
    }

    @Override
    public boolean preySeen(Animal observer) {
        for (Lifeform lifeform : lifeforms) {
            if (lifeform instanceof Animal animal && animal != observer
                    && (animal.isDead() ? animal.hasEdibleBiomass() :
                        !observer.getSpecies().equals(animal.getSpecies()))) return true;
        } return false;
    }

    @Override
    public boolean corpseSeen(Animal observer) {
        for (Lifeform lifeform : lifeforms) {
            if (lifeform instanceof Animal animal && animal != observer
                    && animal.isDead() && animal.hasEdibleBiomass()) return true;
        }
        return false;
    }

    @Override
    public boolean mateSeen(Animal observer) {
        if (observer == null || !observer.canReproduce()) return false;
        for (Lifeform lifeform : lifeforms) {
            if (lifeform instanceof Animal animal && observer.canMateWith(animal)) return true;
        }
        return false;
    }

    public boolean plantSeen() {
        for (Lifeform lifeform : lifeforms) {
            if (lifeform instanceof Plant plant && !plant.isDead()
                    && plant.getBiomass().amount() > 0.05) {
                return true;
            }
        }
        return false;
    }

    public void clear() {
        area = null;
        lifeforms.clear();
    }

    /// Getter
    public Tile[] getArea() { return area; }

    public Set<Lifeform> getLifeforms() {
        return Collections.unmodifiableSet(lifeforms);
    }

    /// Setter
    public void setArea(Tile[] area) {
        this.area = area;
    }

    public void setLifeforms(Set<Lifeform> lifeforms) {
        this.lifeforms = lifeforms;
    }
}
