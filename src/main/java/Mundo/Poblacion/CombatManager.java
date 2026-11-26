package Mundo.Poblacion;

import Algoritmos.Randomizer;
import Organismos.Animal;

public final class CombatManager {
    public static void startCombat(Animal attacker, Animal defender) {
        double aForce = attacker.getOffensiveForce();
        double dForce = defender.getDefensiveForce();

        double probability = aForce / (aForce + dForce);

        if (Randomizer.probability(probability))
            defender.receiveDamage(aForce);
        else attacker.receiveDamage(dForce);

    }
}
