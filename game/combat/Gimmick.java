package combat;

import java.util.Optional;

/**
 * A rule that changes how one fight plays out. Every boss gets its own mix of
 * gimmicks, which is what makes each fight feel different.
 *
 * <p>Every method has a do-nothing default, so a gimmick overrides only the
 * moments it cares about. A gimmick may keep its own state in fields (a charge
 * counter, an "already enraged" flag), so create fresh gimmicks for each fight.
 * See {@code combat.gimmicks} for examples.
 */
public interface Gimmick {

    /** Called once before the first round. */
    default void onBattleStart(Battle battle) {}

    /** Called at the start of each round, before the player acts. */
    default void onRoundStart(Battle battle) {}

    /**
     * Stops the player from choosing an action this turn.
     *
     * @return the reason shown to the player, or {@code null} if the action is allowed
     */
    default String blockedReason(Battle battle, Battle.PlayerAction action) {
        return null;
    }

    /**
     * Changes damage the player is about to deal, before blocking is applied.
     *
     * @return the new damage; negative values are treated as 0
     */
    default int modifyDamageToEnemy(Battle battle, int amount, DamageSource source) {
        return amount;
    }

    /** Called after the enemy takes damage (the amount is what it actually lost). */
    default void onEnemyDamaged(Battle battle, int dealt, DamageSource source) {}

    /** Called after the player takes damage (the amount is what they actually lost). */
    default void onPlayerDamaged(Battle battle, int dealt) {}

    /**
     * Picks the enemy's action for this turn instead of the default d20 behavior.
     * The first gimmick to return an action wins.
     *
     * @return the action, or an empty Optional to let the next gimmick (or the default) decide
     */
    default Optional<EnemyAction> chooseEnemyAction(Battle battle) {
        return Optional.empty();
    }

    /** Changes whatever action the enemy chose, for example to boost its attacks. */
    default EnemyAction modifyEnemyAction(Battle battle, EnemyAction action) {
        return action;
    }

    /** Called at the end of each round that nobody has won yet. */
    default void onRoundEnd(Battle battle) {}

    /** Called once when the fight is over. */
    default void onBattleEnd(Battle battle, Battle.Outcome outcome) {}
}
