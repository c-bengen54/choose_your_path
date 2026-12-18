package combat;

/**
 * A special move the player can learn.
 *
 * <p>A skill's behavior is an {@link Action} that works through the
 * {@link Battle}, so every point of damage goes through the same pipeline as a
 * basic attack. That is what lets a boss's gimmicks see and react to it.
 */
public class Skill {

    /** What a skill does when used. The power cost is already paid by the time this runs. */
    @FunctionalInterface
    public interface Action {
        void run(Battle battle);
    }

    private final String id;
    private final String name;
    private final String description;
    private final int powerCost;
    private final Action action;

    /**
     * Creates a skill.
     *
     * @param id          the skill's unique id, which is what gets saved; must not be blank
     * @param name        the display name; must not be blank
     * @param description the text shown to the player
     * @param powerCost   the power spent to use it; must not be negative
     * @param action      what it does; must not be null
     * @throws IllegalArgumentException if any argument is invalid
     */
    public Skill(String id, String name, String description, int powerCost, Action action) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Skill id cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Skill name cannot be blank.");
        }
        if (powerCost < 0) {
            throw new IllegalArgumentException("Skill power cost cannot be negative.");
        }
        if (action == null) {
            throw new IllegalArgumentException("Skill action cannot be null.");
        }
        this.id = id;
        this.name = name;
        this.description = (description == null) ? "" : description;
        this.powerCost = powerCost;
        this.action = action;
    }

    /**
     * Runs the skill. {@link Battle} checks and spends the power cost first, so
     * call this through a battle rather than directly.
     *
     * @param battle the fight the skill is used in
     */
    public void execute(Battle battle) {
        action.run(battle);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getPowerCost() { return powerCost; }
}
