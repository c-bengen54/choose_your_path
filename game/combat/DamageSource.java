package combat;

/**
 * Where damage to an enemy came from. Gimmicks use this to make a boss
 * resist, ignore, or punish certain kinds of damage.
 */
public enum DamageSource {
    /** The basic attack. */
    ATTACK,
    /** A learned skill. */
    SKILL,
    /** A consumable or other item. */
    ITEM,
    /** A DoT Effect */
    EFFECT
}
