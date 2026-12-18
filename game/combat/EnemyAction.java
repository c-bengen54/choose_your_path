package combat;

/**
 * One thing an enemy does on its turn.
 *
 * <p>An action is plain data: it only describes what the enemy wants to do, and
 * {@link Battle} decides how to carry it out. That lets a gimmick pick, replace,
 * or change an action without touching the battle loop.
 *
 * @param kind    what kind of action this is
 * @param amount  the damage for {@link Kind#ATTACK}, the health restored for
 *                {@link Kind#HEAL}, or the fraction of damage blocked (0 to 1)
 *                for {@link Kind#GUARD}; ignored for {@link Kind#WAIT}
 * @param message text shown when the action happens; {@code null} is stored as
 *                an empty string
 */
public record EnemyAction(Kind kind, double amount, String message) {

    /** The kinds of thing an enemy can do. */
    public enum Kind { ATTACK, HEAL, GUARD, WAIT }

    /**
     * Validates the fields.
     *
     * @throws IllegalArgumentException if the kind is null, the amount is
     *                                  negative, or a guard blocks more than 100%
     */
    public EnemyAction {
        if (kind == null) {
            throw new IllegalArgumentException("Action kind cannot be null.");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Action amount cannot be negative.");
        }
        if (kind == Kind.GUARD && amount > 1) {
            throw new IllegalArgumentException("A guard cannot block more than 100%.");
        }
        if (message == null) {
            message = "";
        }
    }

    /** Creates an attack that deals the given damage. */
    public static EnemyAction attack(int damage, String message) {
        return new EnemyAction(Kind.ATTACK, damage, message);
    }

    /** Creates a heal that restores the given health. */
    public static EnemyAction heal(int amount, String message) {
        return new EnemyAction(Kind.HEAL, amount, message);
    }

    /** Creates a guard that blocks a fraction (0 to 1) of damage until the enemy's next turn. */
    public static EnemyAction guard(double blockedFraction, String message) {
        return new EnemyAction(Kind.GUARD, blockedFraction, message);
    }

    /** Creates an action that does nothing but show a message, such as charging up. */
    public static EnemyAction doNothing(String message) {
        return new EnemyAction(Kind.WAIT, 0, message);
    }

    /** Returns a copy of this action with a different amount. */
    public EnemyAction withAmount(double newAmount) {
        return new EnemyAction(kind, newAmount, message);
    }
}
