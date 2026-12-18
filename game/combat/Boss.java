package combat;

import characters.bear5;

import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.function.Supplier;

/**
 * The recipe for a boss fight: an enemy definition plus the gimmicks that make
 * the fight unique.
 *
 * <p>Gimmicks hold state during a fight, so a boss stores a {@link Supplier} that
 * builds a fresh list each time. That way retrying a fight after losing starts
 * from a clean slate.
 */
public class Boss {
    private final EnemyType type;
    private final Supplier<List<Gimmick>> gimmicks;

    /**
     * Creates a boss.
     *
     * @param type     the boss's stats; must not be null
     * @param gimmicks builds the boss's gimmicks for one fight; must not be null
     * @throws IllegalArgumentException if either argument is null
     */
    public Boss(EnemyType type, Supplier<List<Gimmick>> gimmicks) {
        if (type == null || gimmicks == null) {
            throw new IllegalArgumentException("A boss needs a type and gimmicks.");
        }
        this.type = type;
        this.gimmicks = gimmicks;
    }

    public EnemyType getType() {
        return type;
    }

    /**
     * Sets up a fresh fight against this boss at full health.
     *
     * @param player the player
     * @param in     the scanner shared with the rest of the game
     * @param rng    the random source for the fight
     * @return a battle ready to {@link Battle#run() run}
     */
    public Battle createBattle(bear5 player, Scanner in, Random rng) {
        Battle battle = new Battle(player, new Enemy(type), in, rng);
        for (Gimmick gimmick : gimmicks.get()) {
            battle.addGimmick(gimmick);
        }
        return battle;
    }

    /** Same as {@link #createBattle(bear5, Scanner, Random)} with a new random source. */
    public Battle createBattle(bear5 player, Scanner in) {
        return createBattle(player, in, new Random());
    }
}
