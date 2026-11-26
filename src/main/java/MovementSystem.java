/** Movimiento discreto mediante A*: respeta límites, ocupación y terreno. */
public final class MovementSystem {
    /*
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
    
     */
}