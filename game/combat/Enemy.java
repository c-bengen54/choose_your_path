package combat;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import characters.Combatant;

/**
 * A live enemy in a fight. Its fixed stats come from an {@link EnemyType}, and
 * it tracks its own current health and statuses, so two goblins share one
 * definition but have separate health.
 */
public class Enemy implements Combatant {
    private final EnemyType type;
    private int health;

    /** Status name to turns remaining. */
    private final Map<String, Integer> statuses = new LinkedHashMap<>();

    /**
     * Creates an enemy at full health.
     *
     * @param type the kind of enemy; must not be null
     * @throws IllegalArgumentException if the type is null
     */
    public Enemy(EnemyType type) {
        if (type == null) {
            throw new IllegalArgumentException("Enemy type cannot be null.");
        }
        this.type = type;
        this.health = type.maxHealth();
    }

    public String getName() {
        return type.name();
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return type.maxHealth();
    }

    public int getAttack() {
        return type.attack();
    }

    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public void takeDamage(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("The damage cannot be negative.");
        }
        health = Math.max(0, health - amount);
    }

    public void takeDamage(int amount, double multiplier) {
        if (multiplier < 0 || amount < 0) {
            throw new IllegalArgumentException("Multiplier cannot be negative.");
        }
        takeDamage((int) Math.min(Integer.MAX_VALUE, Math.round(amount * multiplier)));
    }

    @Override
    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("The heal amount cannot be negative.");
        }
        health = (int) Math.min(type.maxHealth(), (long) health + amount);
    }

    /** Enemies have no power, so this does nothing. */
    @Override
    public void restorePower(int amount) {
    }

    /**
     * Applies a status. If it is already active, the longer duration is kept.
     */
    @Override
    public void addStatus(String status, int turns) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status cannot be null or blank.");
        }
        if (turns <= 0) {
            throw new IllegalArgumentException("The turns must be positive.");
        }
        statuses.merge(status, turns, Math::max);
    }

    /** Returns a read-only view of active statuses (name to turns remaining). */
    public Map<String, Integer> getStatuses() {
        return Collections.unmodifiableMap(statuses);
    }
}
