package Mundo.Poblacion;

import Algoritmos.Randomizer;
import Organismos.Animal;
import Organismos.Componentes.Biomass;
import Organismos.Lifeform;

/** Ejecuta la limpieza de un organismo muerto y devuelve sus nutrientes al suelo. */
public final class CorpsesManager {
    public Biomass decompose(Lifeform lifeform) {
        if (lifeform == null) return null;

        Biomass biomass = lifeform.getReserve();
        if (biomass.amount() > 0) return biomass.extract(factor(lifeform));

        return lifeform.getBiomass().extract(factor(lifeform));
    }

    public boolean decomposed(Lifeform lifeform) {
        return lifeform.getBiomass().amount() <= 0;
    }

    private double factor(Lifeform lifeform) {
        double factor = Randomizer.randomRange(65,100) / 1000.0;
        if (lifeform instanceof Animal)
            factor *= Randomizer.randomRange(10,20);
        return factor;
    }
}
