package simulacion2D.control;

import Mundo.Fisico.World;

import javax.swing.Timer;
import java.util.Objects;
import java.util.function.Consumer;

/** Coordina los turnos reales de World sin volver a implementar su lógica. */
public final class SimulationController {
    private static final int MIN_DELAY_MS = 40;
    private static final int MAX_DELAY_MS = 2000;

    private final World world;
    private final Timer timer;

    private long turnCount;
    private boolean running;
    private Runnable updateListener = () -> { };
    private Consumer<RuntimeException> errorListener = ex -> { };

    public SimulationController(World world) {
        this.world = Objects.requireNonNull(world, "world no puede ser null");
        this.timer = new Timer(333, event -> advanceOneTurn());
        this.timer.setCoalesce(true);
    }

    public void start() {
        if (running) {
            return;
        }
        running = true;
        timer.start();
        updateListener.run();
    }

    public void pause() {
        if (!running) {
            return;
        }
        running = false;
        timer.stop();
        updateListener.run();
    }

    /** Ejecuta exactamente un turno real, incluso cuando la simulación está pausada. */
    public void step() {
        advanceOneTurn();
    }

    public void setDelayMillis(int delayMillis) {
        int boundedDelay = Math.max(MIN_DELAY_MS, Math.min(MAX_DELAY_MS, delayMillis));
        timer.setDelay(boundedDelay);
        timer.setInitialDelay(boundedDelay);
    }

    public void setUpdateListener(Runnable listener) {
        this.updateListener = listener != null ? listener : () -> { };
    }

    public void setErrorListener(Consumer<RuntimeException> listener) {
        this.errorListener = listener != null ? listener : ex -> { };
    }

    public boolean isRunning() {
        return running;
    }

    public long getTurnCount() {
        return turnCount;
    }

    public World getWorld() {
        return world;
    }

    public void shutdown() {
        pause();
        timer.stop();
    }

    private void advanceOneTurn() {
        try {
            // World.turn() actualiza el ambiente y ejecuta Lifeform.turn() para la población.
            world.turn();
            turnCount++;
            updateListener.run();
        } catch (RuntimeException ex) {
            pause();
            errorListener.accept(ex);
        }
    }
}
