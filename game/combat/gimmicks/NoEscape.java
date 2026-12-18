package combat.gimmicks;

import combat.Battle;
import combat.Gimmick;

/** The player can't flee from this fight. */
public class NoEscape implements Gimmick {
    @Override
    public String blockedReason(Battle battle, Battle.PlayerAction action) {
        return action == Battle.PlayerAction.FLEE ? "There is no escaping this fight!" : null;
    }
}
