package combat.gimmicks;

import combat.Battle;
import combat.DamageSource;
import combat.EnemyAction;
import combat.Gimmick;

/**
 * A phase change: once the boss drops to a share of its health, it enrages and
 * every attack hits harder for the rest of the fight.
 */
public class Enrage implements Gimmick {
    private final double healthFraction;
    private final double attackMultiplier;
    private boolean enraged = false;

    /**
     * @param healthFraction   enrage at or below this share of max health, 0 to 1
     * @param attackMultiplier how much stronger attacks get; must not be negative
     */
    public Enrage(double healthFraction, double attackMultiplier) {
        if (healthFraction < 0 || healthFraction > 1 || attackMultiplier < 0) {
            throw new IllegalArgumentException("Invalid enrage settings.");
        }
        this.healthFraction = healthFraction;
        this.attackMultiplier = attackMultiplier;
    }

    @Override
    public void onEnemyDamaged(Battle battle, int dealt, DamageSource source) {
        var enemy = battle.enemy();
        if (!enraged && enemy.isAlive() && enemy.getHealth() <= enemy.getMaxHealth() * healthFraction) {
            enraged = true;
            battle.say("\n" + enemy.getName() + " is ENRAGED! Its attacks hit harder now.");
        }
    }

    @Override
    public EnemyAction modifyEnemyAction(Battle battle, EnemyAction action) {
        if (enraged && action.kind() == EnemyAction.Kind.ATTACK) {
            return action.withAmount(action.amount() * attackMultiplier);
        }
        return action;
    }
}
