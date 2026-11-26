package Organismos;

import Algoritmos.Randomizer;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.GenesTemplates;
import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Componentes.Biomass;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Organos.Cerebro.Comportamiento.Comportamientos.Behavior;
import Organismos.Organos.Cerebro.Comportamiento.Stimuli;
import Organismos.Organos.Cerebro.Comportamiento.Stimulus;
import Organismos.Organos.Cerebro.Comportamiento.StimulusInfo;
import Organismos.Organos.Cerebro.Regiones.Thalamus;
import Organismos.Organos.Stomach;
import Organismos.Organos.Cerebro.Brain;

import java.util.List;
import java.util.Map;

public class Animal extends Lifeform {
    /// Atributos
    private int cooldown;
    private int awakeTime;
    private Boolean sex;

    private final Brain brain;
    private final Stomach stomach;

    private Tile[] myArea;

    /// Constructor
    public Animal(Genome genome, Map<Stimulus, StimulusInfo> stimuli) {
        super(genome);
        this.awakeTime = 0;
        this.sex = null;
        this.brain = new Brain(new Thalamus(stimuli));
        this.stomach = new Stomach(genome.stomachCapacity(),
                genome.get(Gen.DIGESTION_RATE));
        this.myArea = null;
    }

    public Animal() {
        this(new Genome(GenesTemplates.animalTemplate()),
                Stimuli.animalStimuli());
    }

    /// Ciclo de vida
    @Override
    public void turn() {
        addEnergy(stomach.process()); metabolism();

        int vision = genome.get(Gen.VISION_RANGE);

        /// Información del turno
        World world = World.getWorld();
        Tile location = world.getTile(this);

        for (int i = 0; i < genome.get(Gen.MOVEMENT_POINTS); i++) {
            if (myArea == null) myArea = brain.nearbyTiles
                    (world,location,vision);
            List<Lifeform> lifeforms = brain.nearbyLifeforms(myArea);
            execute(brain.selectBehavior(world,myArea,lifeforms),lifeforms);
        }

        if (health < genome.get(Gen.MAX_HEALTH)) curation();
    }

    private void execute(Behavior behavior, List<Lifeform> lifeforms) {
        behavior.execute
                (this,lifeforms);
    }

    /// Métodos de alimentación
    public void consumeFromLifeform(Lifeform lifeform) {
        double damage = lifeform.receiveDamage(genome.getNorm(Gen.JAW_STRENGTH));
        Biomass food = null;
        if (lifeform instanceof Plant)
            food = extractFromLifeform(lifeform, damage);
        else if (lifeform.isDead())
            food = extractFromLifeform(lifeform,damage);

        if (food != null) stomach.ingest(food);
    }

    private Biomass extractFromLifeform(Lifeform lifeform, double amount) {
        Biomass biomass = lifeform.reserve.extract(amount);
        if (biomass.amount() > 0) return biomass;
        return lifeform.biomass.extract(amount);
    }

    public double distance(Tile a, Tile b) {
        int dr = a.getRow() - b.getRow();
        int dc = a.getCol() - b.getCol();

        return Math.sqrt(dr * dr + dc * dc);
    }

    /// Métodos de movimiento
    private void movement() {
        World world = World.getWorld();
        while (true) {
            Tile tile = world.getTile(this);
            Tile[] tiles = world.getNeighborTiles(tile.getRow(),
                    tile.getCol(),1);
            Tile returned = (Tile) Randomizer.choose(tiles);
            if (returned != tile) {
                movement(returned);
                return;
            }
        }
    }

    private void movement(Tile tile) {
        World world = World.getWorld();
        Tile from = world.getTile(this);

        int dr=Integer.compare(tile.getRow(),from.getRow());
        int dc=Integer.compare(tile.getCol(),from.getCol());

        int[][] candidates={{dr,dc},{dr,0},{0,dc},{-dr,dc},{dr,-dc},{0,0}};
        for(int[] d:candidates){
            if(d[0]==0 && d[1]==0) continue;
            int r=from.getRow()+d[0], c=from.getCol()+d[1];
            Tile next=world.getTile(r,c);
            if(next!=null && next.getSurface()==null){
                Object occupant=from.getSurface();
                if(occupant!=null) {
                    from.setSurface(null);
                    next.setSurface(occupant);
                    world.move(this,);
                    world.updateLocation((Organismos.Lifeform)occupant,next);
                }
            }
        }
    }

    /// Métodos metabolicos
    @Override
    protected void metabolism() {
        useEnergy(getQuota());

        brain.updateNeeds(genome,energy,
                stomach.getUsedCapacity(),awakeTime);
    }

    /// Métodos reproductivos
    @Override
    protected void reproduction() {

    }

    private boolean canReproduce() {
        return !isGrowing() && hasEnergy(genome.get(Gen.MAX_ENERGY)*0.65);
    }

    /// Getters
    private int getVisionRange() {
        return genome.get(Gen.VISION_RANGE);
    }

    // Métodos energéticos
    public void progressAwakeTime() {
        awakeTime++;
    }

    // Métodos reproductivos

    // Métodos de movimiento

    // Métodos de consulta


    /// Otros
    @Override
    public boolean caOccupy(Tile tile) {
        if (tile == null) return false;
        if (tile.getTypeofTerrain().isWater()) return false;
        return tile.getSurface() == null;
    }

    @Override
    public void attachToWorld(Tile tile) {
        tile.setSurface(this);
    }

    @Override
    public String toString() {
        double diet = genome.getNorm(Gen.DIET);
        if (diet > 7.5) return "C";
        if (diet > 2.5) return "O";
        return "H";
    }

    @Override
    public String getStatus() {
        return super.getStatus() +
            String.format(" | Hambre %.0f Sueño %.0f",
                brain.getHunger(),brain.getSleep());
    }
}
