package Mundo.Poblacion;

import Algoritmos.Randomizer;
import Organismos.Animal;
import Organismos.Componentes.Biomass;
import Organismos.Lifeform;

/** Ejecuta la limpieza de un organismo muerto y devuelve sus nutrientes al suelo. */
public final class CorpsesManager {
    public void decompose(Lifeform lifeform) {
        if (lifeform == null) return;
        double factor = factor(lifeform);
        if (lifeform.getReserve().amount() > 0.01) lifeform.getReserve()
                .decrease(Math.min(lifeform.getReserve().amount(), factor));
        else lifeform.getBiomass()
                .decrease(Math.min(lifeform.getBiomass().amount(), factor));
    }

    public boolean decomposed(Lifeform lifeform) {
        return lifeform == null || (lifeform.getBiomass().amount() <= 0.01
                && lifeform.getReserve().amount() <= 0.01);
    }

    private double factor(Lifeform lifeform) {
        double factor = Randomizer.randomRange(65,100) / 1000.0;
        if (lifeform instanceof Animal)
            factor *= Randomizer.randomRange(10,20);
        return factor;
    }
}
