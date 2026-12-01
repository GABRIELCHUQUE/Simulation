package Organismos.Reproduccion;

import Algoritmos.Randomizer;
import Estructuras.Generales.GraphNode;
import Estructuras.Plantas.Root;
import Estructuras.Plantas.RootSystem;

import Mundo.Fisico.Terrain;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;

import Organismos.Componentes.Genetica.Genome;
import Organismos.Plant;

import java.util.HashSet;
import java.util.Set;

public class Fragmentation implements ReproducePlStrategy {
    @Override
    public boolean reproduction(Plant plant) {
        if (plant == null || plant.isDead()) return false;

        World world = World.getWorld();
        RootSystem parentSystem = plant.getRootSystem();

        if (parentSystem == null) return false;

        Root candidate = fragmentCandidate(parentSystem);
        if (candidate == null) return false;

        Tile tile = parentSystem.getLocation(candidate);

        if (!isValidBirthSite(tile)) return false;

        RootSystem childSystem = new RootSystem();
        childSystem.addCentralNode(candidate, tile);

        Genome genome = plant.replicateGenes();

        Plant descendant = new Plant(genome, plant.getSpecies(),
                genome.birthBiomass(plant), childSystem);

        descendant.addEnergy(genome.birthEnergy(plant));

        if (!world.insertLifeform(
                descendant,
                tile.getRow(),
                tile.getCol())) {
            return false;
        }

        parentSystem.removeNode(candidate);
        world.recordBirth(descendant);
        return true;
    }

    private boolean isValidBirthSite(Tile tile) {
        return tile != null
                && tile.getTypeofTerrain() == Terrain.EARTH
                && tile.getSoil() == null;
    }

    private Root fragmentCandidate(RootSystem system) {
        if (system == null || system.size() <= 3) return null;

        Root selected = null; int count = 0;

        for (GraphNode node : system.keySet()) {
            if (!(node instanceof Root root)) continue;
            if (root == system.getRoot() || root.getConnections().size() != 1)
                continue;

            if (Randomizer.nextInt(++count) == 0) selected = root;
        }return selected;
    }
}
