package Mundo.Poblacion;

import Algoritmos.Randomizer;
import Mundo.Fisico.World;
import Organismos.Animal;

public final class CombatManager {
    private CombatManager() { }

    public static boolean startCombat(Animal attacker, Animal defender) {
        if (attacker == null || defender == null || attacker == defender
                || attacker.isDead() || defender.isDead()){
            return false;

        }

        double attackForce = attacker.getOffensiveForce();
        double defenseForce = defender.getDefensiveForce();

        double probability = attackForce / (attackForce + defenseForce);

        if (Randomizer.probability(probability)) {
            defender.receiveDamage(attackForce);
            if (defender.isDead()) {World.getWorld().recordKill(attacker, defender);
                return true;}
        } else attacker.receiveDamage(defenseForce);

        return false;
    }
}
