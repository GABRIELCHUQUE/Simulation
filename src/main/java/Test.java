import Mundo.Fisico.World;
import Organismos.Animal;
import Organismos.Lifeform;
import Organismos.Plant;
import Organismos.Componentes.Comportamientos.BehaviorFactory;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Componentes.Templates;
import Organismos.Componentes.UtilityAI.UtilityDecision;

/** Prueba manual mínima del motor de simulación. */
public final class Test {
    private Test() {
    }

    public static void main(String[] args) {
        World world = World.getWorld(5, 5);
        world.insertLifeform(new Plant(), 2, 2);
        world.getMap().print();
        System.out.println("-----------------");

        /*
        Animal animal = new Animal(
                new Genome(Templates.animalTemplate()),
                BehaviorFactory.defaultBehaviors()
        );
        world.insertLifeform(animal, 1, 1);

         */

        for (int turn = 1; turn <= 100; turn++) {
            world.turn();
            System.out.printf("Turno %d | Población %d | Luz %d | Humedad %.2f%n",
                    turn, world.getPopSize(), world.getLightLv(), world.getHumidityLv());
            for (Lifeform lifeform : world.getLifeforms()) {
                System.out.println(lifeform.getStatus());
                if (lifeform instanceof Animal currentAnimal) {
                    UtilityDecision decision = currentAnimal.getLastDecision();
                    if (decision != null) {
                        System.out.printf("  IA: %s (peso %d) | pesos %s%n",
                                decision.selectedStimulus(),
                                decision.selectedWeight(),
                                decision.weights());
                    }
                }
            }
            System.out.println("-----------------");
        }

        world.getMap().print();
    }
}
