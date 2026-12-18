package combat;

/**
 * The definition of a kind of enemy, shared by every enemy of that kind.
 *
 * <p>This is the enemy equivalent of an {@link items.Item}: unchanging data.
 * A live enemy in a fight is an {@link Enemy}, which tracks its own health.
 *
 * @param id        the unique, stable identifier (for example {@code "goblin"})
 * @param name      the display name
 * @param maxHealth the health an enemy of this type starts with; must be positive
 * @param attack    the damage of its basic attack; must not be negative
 */
public record EnemyType(String id, String name, int maxHealth, int attack) {

    /**
     * Validates the fields.
     *
     * @throws IllegalArgumentException if the id or name is blank, the max health
     *                                  is not positive, or the attack is negative
     */
    public EnemyType {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Enemy id cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Enemy name cannot be blank.");
        }
        if (maxHealth <= 0) {
            throw new IllegalArgumentException("Enemy max health must be positive.");
        }
        if (attack < 0) {
            throw new IllegalArgumentException("Enemy attack cannot be negative.");
        }
    }
}
