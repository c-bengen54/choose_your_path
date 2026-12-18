package combat.gimmicks;

import combat.Battle;
import combat.EnemyAction;
import combat.Gimmick;

import java.util.Optional;

/**
 * The boss spends a few turns charging, then unleashes one huge attack. The
 * charge is announced, so a smart player saves their Defend for the release.
 */
public class ChargedAttack implements Gimmick {
    private final int chargeTurns;
    private final double multiplier;
    private int charged = 0;

    /**
     * @param chargeTurns how many turns the boss charges before attacking; must be positive
     * @param multiplier  the release attack's damage as a multiple of the boss's attack stat
     */
    public ChargedAttack(int chargeTurns, double multiplier) {
        if (chargeTurns <= 0 || multiplier < 0) {
            throw new IllegalArgumentException("Charge turns must be positive and the multiplier not negative.");
        }
        this.chargeTurns = chargeTurns;
        this.multiplier = multiplier;
    }

    @Override
    public Optional<EnemyAction> chooseEnemyAction(Battle battle) {
        String name = battle.enemy().getName();
        if (charged < chargeTurns) {
            charged++;
            int left = chargeTurns - charged;
            return Optional.of(EnemyAction.doNothing(left > 0
                    ? name + " is gathering power... (" + left + " more turn" + (left == 1 ? "" : "s") + ")"
                    : name + " is about to unleash everything. Brace yourself!"));
        }
        charged = 0;
        int damage = (int) Math.round(battle.enemy().getAttack() * multiplier);
        return Optional.of(EnemyAction.attack(damage, name + " unleashes a devastating blow!"));
    }
}
