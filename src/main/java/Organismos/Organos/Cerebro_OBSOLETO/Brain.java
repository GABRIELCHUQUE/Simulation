package Organismos.Organos.Cerebro_OBSOLETO;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Lifeform;
import Organismos.Organos.Cerebro_OBSOLETO.Regiones.*;

import java.util.List;

public final class Brain {
    /// Atributos
    private final Adaptation adaptation = new Adaptation();
    private final FrontalCortex frontalCortex = new FrontalCortex();
    private final Hippocampus hippocampus = new Hippocampus();
    private final Hypothalamus hypothalamus = new Hypothalamus();
    private final Lobes lobes = new Lobes();


    public Tile[] nearbyTiles(World world, Tile tile, int vision) {
        return lobes.nearby(world,tile,vision);
    }

    public List<Lifeform> nearbyLifeforms(Tile[] tiles) {
        return lobes.lifeforms(tiles);
    }

    public void updateNeeds(Genome genome, double energy, double stomachCapacity, int awakeTime) {
        hypothalamus.updateHunger(energy,genome.get(Gen.MAX_ENERGY),stomachCapacity);
        hypothalamus.updateSleep(awakeTime,genome.get(Gen.MAX_AWAKE_TIME));
    }

    /// Getters
    public double getHunger() {
        return (double) hypothalamus.getHunger() / 10;
    }

    public double getSleep() {
        return (double) hypothalamus.getSleep() / 10;
    }
}
