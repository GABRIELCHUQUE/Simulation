package Organismos;

import Mundo.Fisico.Tile;
import Mundo.Fisico.World;
import Organismos.Componentes.Comportamientos.Behavior;
import Organismos.Componentes.Genetica.Gen;
import Organismos.Componentes.Genetica.Genome;
import Organismos.Componentes.UtilityAI.Stimulus;
import Organismos.Organos.Cerebro.Brain;
import Organismos.Organos.Stomach;

import java.util.Map;

public class Animal extends Lifeform {
    /// Atributos
    private final Stomach stomach;
    private final Brain brain;

    private final Boolean sex;

    private int awakeTime;
    private int reproductionCooldown;

    /// Constructor
    public Animal(Genome genome, Map<Stimulus, Behavior> behaviors) {
        super(genome);
        this.stomach = new Stomach(genome.stomachCapacity(),
            genome.get(Gen.DIGESTION_RATE));
        this.brain = new Brain(behaviors);
        this.sex = null;
        this.awakeTime = 0;
        this.reproductionCooldown = 0;
    }

    /// Ciclo de vida
    @Override
    public void turn() {
        addEnergy(stomach.process());
        reduceReproductionCooldown();

        World world = World.getWorld();

        for (int i = 0; i < getMovementPoints(); i++) {
            Tile[] area = brain.myContext(world,
                    world.getTile(this),getVisionRadius());

            brain.updateLifeforms(area);
            Behavior behavior = brain.getBehavior(this);
            execute(behavior,area);
        }
    }

    private void execute(Behavior behavior, Tile[] area) {
        behavior.execute(area,this);
    }

    @Override
    protected void metabolism() {
        useEnergy(getQuota());
    }

    /// Métodos de combate
    public double getOffensiveForce() {
        return biomass.amount()
                * genome.getNorm(Gen.JAW_STRENGTH)
                * getEnergyProp();
    }

    public double getDefensiveForce() {
        return biomass.amount()
                * getHealthProp()
                * getEnergyProp();
    }

    /// Métodos de movimiento

    /// Métodos energéticos
    public void advanceAwakeTime() {
        awakeTime++;
    }

    /// Métodos reproductivos
    public void endReproduction() {
        reproduction();
    }

    @Override
    protected void reproduction() {
        reproductionCooldown = genome.get(Gen.REPRODUCTION_COOLDOWN);
    }

    public void reduceReproductionCooldown() {
        reproductionCooldown = Math.max(0,reproductionCooldown - 1);
    }

    /// Métodos de consulta
    public boolean canReproduce() {
        return !isGrowing() && reproductionCooldown == 0;
    }

    public double getAwakeTimeProp() {
        return (double) awakeTime / genome.get(Gen.MAX_AWAKE_TIME);
    }

    public double getEnergyProp() {
        return energy / genome.get(Gen.MAX_ENERGY);
    }

    public double getStomachProp() {
        return stomach.getUsedCapacity();
    }

    public double getHealthProp() {
        return health / genome.get(Gen.MAX_HEALTH);
    }

    public int getGen(Gen gen) {
        return genome.get(gen);
    }

    private int getMovementPoints() {
        return (int) genome.getNorm(Gen.MOVEMENT_POINTS);
    }

    private int getVisionRadius() {
        return (int) genome.getNorm(Gen.VISION_RADIUS);
    }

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

    /* METODOS NO USADOS CON UTILIDAD
    public class Animal extends Lifeform {
    /// Atributos

    private static final int[][] DIRECTIONS = {
            {-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}
    };

    private static final class SearchNode {
        final int row, col, cost, estimate;
        SearchNode(int row, int col, int cost, int estimate) {
            this.row = row; this.col = col; this.cost = cost; this.estimate = estimate;
        }
    }

    public boolean moveToward(WorldContext world, Tile from, Tile target) {
        if (world == null || from == null || target == null || from == target) return false;
        int rows = world.getRows(), cols = world.getCols();
        int[][] bestCost = new int[rows][cols];
        Tile[][] firstStep = new Tile[rows][cols];
        for (int[] row : bestCost) Arrays.fill(row, Integer.MAX_VALUE);

        PriorityQueue<SearchNode> open = new PriorityQueue<>(Comparator
                .comparingInt((SearchNode n) -> n.estimate)
                .thenComparingInt(n -> n.cost));
        bestCost[from.getRow()][from.getCol()] = 0;
        open.add(new SearchNode(from.getRow(), from.getCol(), 0, heuristic(from, target)));

        while (!open.isEmpty()) {
            SearchNode current = open.poll();
            if (current.cost != bestCost[current.row][current.col]) continue;
            Tile currentTile = world.getTile(current.row, current.col);
            if (currentTile != from && distance(currentTile, target) <= 1)
                return world.moveLifeform(from.getSurface(), from,
                        firstStep[current.row][current.col]);

            for (int[] direction : DIRECTIONS) {
                int row = current.row + direction[0];
                int col = current.col + direction[1];
                if (!world.exists(row, col)) continue;
                Tile next = world.getTile(row, col);
                if (next.getTypeofTerrain() != Terrain.EARTH) continue;
                if (next.getSurface() != null && next != target) continue;
                if (next == target && next.getSurface() != null) continue;

                int candidateCost = current.cost + 1;
                if (candidateCost >= bestCost[row][col]) continue;
                bestCost[row][col] = candidateCost;
                firstStep[row][col] = currentTile == from ? next : firstStep[current.row][current.col];
                open.add(new SearchNode(row, col, candidateCost,
                        candidateCost + heuristic(next, target)));
            }
        }
        return false;
    }

    private int heuristic(Tile from, Tile target) { return distance(from, target); }
    private int distance(Tile a, Tile b) {
        return Math.max(Math.abs(a.getRow() - b.getRow()), Math.abs(a.getCol() - b.getCol()));
    }

    public boolean moveAway(WorldContext world, Tile from, Tile threat) {
        if (world == null || from == null) return false;
        Tile best = null;
        int bestDistance = -1;
        for (Tile tile : world.getNeighborTiles(from.getRow(), from.getCol(), 1)) {
            if (tile == from || tile.getSurface() != null || tile.getTypeofTerrain() != Terrain.EARTH) continue;
            int distance = threat == null ? 0 : distance(tile, threat);
            if (distance > bestDistance) { bestDistance = distance; best = tile; }
        }
        return move(world, from, best);
    }

    public boolean moveRandom(WorldContext world, Tile from) {
        if (world == null || from == null) return false;
        List<Tile> candidates = new ArrayList<>();
        for (Tile tile : world.getNeighborTiles(from.getRow(), from.getCol(), 1))
            if (tile != from && tile.getSurface() == null && tile.getTypeofTerrain() == Terrain.EARTH)
                candidates.add(tile);
        if (candidates.isEmpty()) return false;
        Collections.shuffle(candidates, world.getRandom());
        return move(world, from, candidates.get(0));
    }

    public boolean moveRandomAvoid(WorldContext world, Tile from, int dangerRow, int dangerCol, int radius) {
        if (world == null || from == null) return false;
        List<Tile> safe = new ArrayList<>(), all = new ArrayList<>();
        for (Tile tile : world.getNeighborTiles(from.getRow(), from.getCol(), 1)) {
            if (tile == from || tile.getSurface() != null || tile.getTypeofTerrain() != Terrain.EARTH) continue;
            all.add(tile);
            int distance = Math.max(Math.abs(tile.getRow() - dangerRow), Math.abs(tile.getCol() - dangerCol));
            if (distance > radius) safe.add(tile);
        }
        List<Tile> options = safe.isEmpty() ? all : safe;
        if (options.isEmpty()) return false;
        Collections.shuffle(options, world.getRandom());
        return move(world, from, options.get(0));
    }

    private boolean move(WorldContext world, Tile from, Tile next) {
        if (next == null || next == from || from.getSurface() == null) return false;
        return world.moveLifeform(from.getSurface(), from, next);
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
}



    * */
}
