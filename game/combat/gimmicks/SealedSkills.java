package combat.gimmicks;

import combat.Battle;
import combat.Gimmick;

/** Skills are sealed every few rounds, so the player has to fight the old-fashioned way. */
public class SealedSkills implements Gimmick {
    private final int every;

    /** @param every skills are sealed on every Nth round (2 means rounds 2, 4, 6...); must be at least 2 */
    public SealedSkills(int every) {
        if (every < 2) {
            throw new IllegalArgumentException("Skills must be usable at least some of the time.");
        }
        this.every = every;
    }

    @Override
    public void onRoundStart(Battle battle) {
        if (battle.round() % every == 0) {
            battle.say("\nA strange force seals your skills this round.");
        }
    }

    @Override
    public String blockedReason(Battle battle, Battle.PlayerAction action) {
        if (action == Battle.PlayerAction.SKILL && battle.round() % every == 0) {
            return "Your skills are sealed this round!";
        }
        return null;
    }
}
