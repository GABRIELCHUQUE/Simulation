package Organismos.Componentes.Comportamientos;

import Algoritmos.Randomizer;
import Mundo.Configuracion.Parameters;
import Mundo.Fisico.Terrain;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;

import java.util.ArrayList;
import java.util.List;

public class Mating {

    public boolean canMateWith(Animal other) {
        return other != null && other != this && canReproduce() && other.canReproduce()
                && getDietCategory() == other.getDietCategory();
    }

    /** Crea un descendiente con genoma combinado si existe una casilla libre cercana. */
    public boolean reproduceWith(Animal partner) {
        if (!canMateWith(partner)) return false;

        World world = World.getWorld();
        Tile myTile = world.getTile(this);
        Tile partnerTile = world.getTile(partner);
        if (myTile == null || partnerTile == null) return false;

        List<Tile> birthSites = new ArrayList<>();
        addBirthSites(world.getNeighborTiles(myTile.getRow(), myTile.getCol(), 1), birthSites);
        addBirthSites(world.getNeighborTiles(partnerTile.getRow(), partnerTile.getCol(), 1), birthSites);
        Tile birthTile = Randomizer.choose(birthSites);
        if (birthTile == null) return false;

        Genome childGenome = genome.combine(partner.genome);
        Animal offspring = new Animal(childGenome,
                BehaviorFactory.defaultBehaviors(childGenome.getNorm(Gen.DIET)));
        offspring.initializeNewborn(Parameters.Animal.OFFSPRING_INITIAL_ENERGY_FACTOR, 0.45);
        if (!world.canAddAnimal(offspring)) return false;

        if (!world.insertLifeform(offspring, birthTile.getRow(), birthTile.getCol())) return false;

        double cost = genome.get(Gen.MAX_ENERGY) * Parameters.Animal.MATING_ENERGY_COST_FACTOR;
        useEnergy(cost);
        partner.useEnergy(cost);
        finishReproduction();
        partner.finishReproduction();
        world.recordBirth(offspring);
        return true;
    }


    private void addBirthSites(Tile[] candidates, List<Tile> birthSites) {
        if (candidates == null) return;
        for (Tile tile : candidates) {
            if (tile != null && tile.getTypeofTerrain() == Terrain.EARTH
                    && tile.getSurface() == null && !birthSites.contains(tile)) {
                birthSites.add(tile);
            }
        }
    }
}
