package combat;

import characters.bear5;
import items.Effects;
import items.Item;
import items.ItemRegistry;
import outpututils.TextUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;

/**
 * One fight between the player and one enemy.
 *
 * <p>A round is: the player acts, then the enemy acts. Both sides can guard,
 * and a guard lasts until that side's next turn. All damage goes through
 * {@link #damageEnemy(int, DamageSource)} and {@link #damagePlayer(int)}, so
 * guards, skills, items, and {@link Gimmick gimmicks} all see the same numbers.
 *
 * <p>By default an enemy acts by rolling a d20 (see {@link #defaultEnemyAction()}).
 * Bosses add gimmicks with {@link #addGimmick(Gimmick)} to bend the rules.
 *
 * <p>Blocking is always a fraction from 0 (nothing blocked) to 1 (everything
 * blocked), for both the player and the enemy.
 */
public class Battle {

    /** How a fight ended. */
    public enum Outcome { WIN, LOSE, FLED }

    /** The things the player can choose to do on their turn. */
    public enum PlayerAction {
        ATTACK("Attack"), SKILL("Use Skill"), DEFEND("Defend"), ITEM("Use Item"), FLEE("Flee");

        private final String label;

        PlayerAction(String label) {
            this.label = label;
        }

        /** Returns the text shown in the menu. */
        public String label() {
            return label;
        }
    }

    /** The kinds of timed effect a skill or item can put on the player. */
    public enum BuffType {
        DEFENSE,
        ATTACK,
        DAMAGE_OVER_TIME
    }

    public enum Target {
        PLAYER,
        ENEMY
    }


    private record Buff(String name, BuffType type, double amount, int roundsLeft, Target target) {}

    private static final String PLAYER_NAME = "bear5";
    private static final String PROMPT = "\033[5m>\033[0m ";

    /** Basic attack: damage is the number you pick times this. */
    private static final int BASIC_ATTACK_SCALE = 2;
    private static final double CRIT_CHANCE = 0.10;
    private static final double OPENING_FLOOR = 0.20;
    private static final double CRIT_MULTIPLIER = 1.5;

    // The enemy's d20 tables, indexed by tier(roll): 1-3, 4-6, 7-9, 10-12, 13-15, 16-19, 20.
    private static final double[] ATTACK_MULT  = {0, 0.5, 1.0, 1.1, 1.3, 1.5, 2.0};
    private static final int[]    HEAL_AMOUNT  = {0, 15, 25, 30, 35, 40, Integer.MAX_VALUE}; // max = full heal
    private static final double[] DEFEND_BLOCK = {0, 0.5, 0.6, 0.7, 0.8, 0.9, 1.0};

    private final bear5 player;
    private final Enemy enemy;
    private final Scanner in;
    private final Random rng;
    private final List<Gimmick> gimmicks = new ArrayList<>();
    private final List<Buff> buffs = new ArrayList<>();

    private int round = 0;
    private double playerBlock = 0;
    private double enemyBlock = 0;

    /**
     * Creates a fight.
     *
     * @param player the player
     * @param enemy  the enemy to fight
     * @param in     the scanner used for every prompt; share the one the rest of
     *               the game uses, since two scanners on System.in fight each other
     * @param rng    the random source for every roll in the fight
     * @throws NullPointerException if any argument is null
     */
    public Battle(bear5 player, Enemy enemy, Scanner in, Random rng) {
        this.player = Objects.requireNonNull(player, "player");
        this.enemy = Objects.requireNonNull(enemy, "enemy");
        this.in = Objects.requireNonNull(in, "in");
        this.rng = Objects.requireNonNull(rng, "rng");
    }

    /** Creates a fight with a new random source. */
    public Battle(bear5 player, Enemy enemy, Scanner in) {
        this(player, enemy, in, new Random());
    }

    /**
     * Adds a gimmick. Gimmicks are asked in the order they were added.
     *
     * @param gimmick the gimmick; must not be null
     * @return this battle, so calls can be chained
     */
    public Battle addGimmick(Gimmick gimmick) {
        gimmicks.add(Objects.requireNonNull(gimmick, "gimmick"));
        return this;
    }

    // ---------------------------------------------------------------- state

    public bear5 player()  { return player; }
    public Enemy enemy()   { return enemy; }
    public Random rng()    { return rng; }

    /** Returns the current round, starting at 1. */
    public int round()     { return round; }

    // ----------------------------------------------------------------- loop

    /**
     * Runs the fight until someone wins or the player flees.
     *
     * @return how the fight ended
     */
    public Outcome run() {
        for (Gimmick g : gimmicks) {
            g.onBattleStart(this);
        }

        Outcome outcome = checkEnd();
        while (outcome == null) {
            round++;
            for (Gimmick g : gimmicks) {
                g.onRoundStart(this);
            }
            outcome = checkEnd();
            if (outcome != null) break;

            showStatus();
            outcome = playerTurn();
            if (outcome == null) outcome = checkEnd();
            if (outcome != null) break;

            enemyTurn();
            outcome = checkEnd();
            if (outcome != null) break;

            tickBuffs();
            for (Gimmick g : gimmicks) {
                g.onRoundEnd(this);
            }
            outcome = checkEnd();
        }

        for (Gimmick g : gimmicks) {
            g.onBattleEnd(this, outcome);
        }
        return outcome;
    }

    /** Returns the outcome if the fight is over, or null if it goes on. A tie goes to the enemy. */
    private Outcome checkEnd() {
        if (!player.isAlive()) return Outcome.LOSE;
        if (!enemy.isAlive())  return Outcome.WIN;
        return null;
    }

    // ----------------------------------------------------------- player turn

    /** Runs the player's turn. Returns FLED if they ran, otherwise null. */
    private Outcome playerTurn() {
        playerBlock = 0;   // last turn's guard has worn off

        while (true) {
            PlayerAction choice = askAction();
            switch (choice) {
                case ATTACK -> { basicAttack(); return null; }
                case SKILL  -> { if (useSkill()) return null; }   // false: backed out, ask again
                case DEFEND -> { defend(); return null; }
                case ITEM   -> { if (useItem()) return null; }
                case FLEE   -> { say("You got away safely."); return Outcome.FLED; }
            }
        }
    }

    private PlayerAction askAction() {
        PlayerAction[] actions = PlayerAction.values();

        StringBuilder menu = new StringBuilder();
        for (int i = 0; i < actions.length; i++) {
            String entry = actions[i].label() + " (" + (i + 1) + ")";
            if (i > 0) {
                menu.append(" | ");
            }
            // Unavailable choices are dimmed.
            menu.append(blockedReason(actions[i]) == null ? entry : "\033[2m" + entry + "\033[0m");
        }
        System.out.println("\n" + menu);

        while (true) {
            PlayerAction choice = actions[readInt(PROMPT, 1, actions.length) - 1];
            String reason = blockedReason(choice);
            if (reason == null) {
                return choice;
            }
            say(reason);
        }
    }

    /** Returns why an action can't be used right now, or null if it can. */
    private String blockedReason(PlayerAction action) {
        for (Gimmick g : gimmicks) {
            String reason = g.blockedReason(this, action);
            if (reason != null) {
                return reason;
            }
        }
        if (action == PlayerAction.SKILL && player.getKnownMoves().isEmpty()) {
            return "You haven't learned any skills yet.";
        }
        if (action == PlayerAction.ITEM && usableItems().isEmpty()) {
            return "You have nothing useful to use.";
        }
        return null;
    }

    /**
     * The basic attack. Pick a number from 0 to a random maximum: the number is
     * your damage (times {@link #BASIC_ATTACK_SCALE}), but the enemy leaves a
     * random opening, and a number bigger than the opening whiffs. Bigger swings
     * hit harder but miss more. A crit always lands and does extra damage.
     */
    private void basicAttack() {
        int max = rng.nextInt(player.getDamage()) + 20;
        int floor = (int) Math.round(max * OPENING_FLOOR);
        System.out.println("Pick a number 0 through " + max + " (Higher hits harder but can miss)");
        int pick = readInt(PROMPT, Integer.MIN_VALUE, Integer.MAX_VALUE);


        if (pick < 0 || pick > max) {
            dramatic("How dare u try to break my fight, how about 0 damage for you then >:(");
            pick = 0;
        }

        int opening = floor + rng.nextInt(max - floor + 5);
        boolean crit = rng.nextDouble() < CRIT_CHANCE;
        if (pick > opening && !crit) {
            say("Your swing goes wide! (the opening was only " + opening + ")");
            return;
        }

        double damage = pick * BASIC_ATTACK_SCALE;
        if (crit) {
            say("You hit a crit!!!");
            damage *= CRIT_MULTIPLIER;
        }
        damageEnemy((int) Math.round(damage), DamageSource.ATTACK);
    }

    /** Lets the player pick a skill. Returns true if one was used, false if they backed out or can't afford it. */
    private boolean useSkill() {
        List<Skill> skills = new ArrayList<>();
        for (String s : player.getKnownMoveIds()){
            skills.add(SkillRegistry.get(s));
        }

        System.out.println("\nYour skills:");
        for (int i = 0; i < skills.size(); i++) {
            Skill s = skills.get(i);
            System.out.println(String.format("%d. %s (%d power)", i + 1, s.getName(), s.getPowerCost()));
            System.out.println(s.getDescription());
        }
        System.out.println("Choose one or input 0 to go back");

        int pick = readInt(PROMPT, 0, skills.size());
        if (pick == 0) {
            return false;
        }

        Skill skill = skills.get(pick - 1);
        if (!player.spendPower(skill.getPowerCost())) {
            say("Not enough power for " + skill.getName() + " (needs " + skill.getPowerCost()
                    + ", you have " + player.getPower() + ").");
            return false;
        }

        say("\n" + PLAYER_NAME + " uses " + skill.getName() + " against " + enemy.getName());
        skill.execute(this);
        return true;
    }

    /**
     * Lets the player pick an item. Damage effects hit the enemy; every other
     * effect (healing, power, statuses) applies to the player.
     *
     * @return true if an item was used, false if they backed out
     */
    private boolean useItem() {
        List<Item> usable = usableItems();

        System.out.println("\nYour items:");
        for (int i = 0; i < usable.size(); i++) {
            Item item = usable.get(i);
            System.out.println(String.format("%d. %s x%d - %s",
                    i + 1, item.name(), player.countOf(item.id()), item.description()));
        }
        System.out.println("Choose one or input 0 to go back");

        int pick = readInt(PROMPT, 0, usable.size());
        if (pick == 0) {
            return false;
        }

        Item item = usable.get(pick - 1);
        say("\n" + PLAYER_NAME + " uses " + item.name());
        for (Effects effect : item.effects()) {
            if (effect.type() == Effects.Type.DAMAGE) {
                damageEnemy(effect.amount(), DamageSource.ITEM);
            } else {
                effect.apply(player);
            }
        }
        if (item.consumable()) {
            player.removeFromInventory(item, 1);
        }
        return true;
    }

    /** Items in the player's inventory that do something (so not keys). */
    private List<Item> usableItems() {
        List<Item> usable = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : player.getInventory().entrySet()) {
            try {
                Item item = ItemRegistry.get(entry.getKey());
                if (!item.effects().isEmpty()) {
                    usable.add(item);
                }
            } catch (IllegalArgumentException notRegistered) {
                // An item that was never registered can't be looked up, so it can't be used.
            }
        }
        return usable;
    }

    private void defend() {
        playerBlock = Math.min(1.0, 0.3 + rng.nextDouble() * 0.8);
        say("You brace yourself and will block " + percent(playerBlock) + " of the next hit.");
    }

    // ------------------------------------------------------------ enemy turn

    private void enemyTurn() {
        enemyBlock = 0;   // last turn's guard has worn off

        EnemyAction action = null;
        for (Gimmick g : gimmicks) {
            action = g.chooseEnemyAction(this).orElse(null);
            if (action != null) break;
        }
        if (action == null) {
            action = defaultEnemyAction();
        }
        for (Gimmick g : gimmicks) {
            action = g.modifyEnemyAction(this, action);
        }
        carryOut(action);
    }

    private void carryOut(EnemyAction action) {
        if (!action.message().isEmpty()) {
            say(action.message());
        }
        switch (action.kind()) {
            case ATTACK -> damagePlayer((int) Math.round(action.amount()));
            case HEAL   -> healEnemy((int) Math.round(action.amount()));
            case GUARD  -> {
                enemyBlock = action.amount();
                say(enemy.getName() + " will block " + percent(enemyBlock) + " of damage until its next turn.");
            }
            case WAIT   -> { }
        }
    }

    /**
     * What an enemy does when no gimmick decides for it: roll a d20, then pick
     * attack, heal, or defend at random. The roll sets how well it goes.
     *
     * @return the enemy's action
     */
    protected EnemyAction defaultEnemyAction() {
        String name = enemy.getName();
        int roll = rng.nextInt(20) + 1;
        dramatic(name + " rolled a " + roll + " (d20)");
        int tier = tier(roll);

        switch (rng.nextInt(3)) {
            case 0 -> {
                int damage = (int) Math.round(enemy.getAttack() * ATTACK_MULT[tier]);
                return EnemyAction.attack(damage, damage == 0 ? name + " swings and misses!" : name + " attacks!");
            }
            case 1 -> {
                int amount = HEAL_AMOUNT[tier];
                return amount == 0
                        ? EnemyAction.doNothing(name + " tries to heal but fumbles.")
                        : EnemyAction.heal(amount, name + " patches itself up.");
            }
            default -> {
                double block = DEFEND_BLOCK[tier];
                return block == 0
                        ? EnemyAction.doNothing(name + " tries to defend but fumbles.")
                        : EnemyAction.guard(block, name + " takes a defensive stance.");
            }
        }
    }

    /** Maps a d20 roll to a table index: 1-3 is 0, 4-6 is 1, ... 16-19 is 5, and 20 is 6. */
    static int tier(int roll) {
        return roll == 20 ? 6 : Math.min((roll - 1) / 3, 5);
    }

    // ---------------------------------------------------------------- damage

    /**
     * Deals damage to the enemy. Gimmicks can change it first, then the enemy's
     * guard blocks a share of what is left.
     *
     * @param raw    the damage before gimmicks and blocking
     * @param source where the damage came from
     * @return the damage the enemy actually lost
     */
    public int damageEnemy(int raw, DamageSource source) {
        int amount = (int) Math.round(Math.max(0, raw) * (1 + attackBonus()));
        for (Gimmick g : gimmicks) {
            amount = Math.max(0, g.modifyDamageToEnemy(this, amount, source));
        }
        int blocked = (int) Math.round(amount * enemyBlock);
        amount -= blocked;

        enemy.takeDamage(amount);
        say(String.format("You deal %d damage to %s%s", amount, enemy.getName(),
                blocked > 0 ? " (" + blocked + " blocked)" : ""));

        for (Gimmick g : gimmicks) {
            g.onEnemyDamaged(this, amount, source);
        }
        return amount;
    }

    /**
     * Deals damage to the player, after the player's guard blocks a share of it.
     * Skills can use this for recoil.
     *
     * @param raw the damage before blocking
     * @return the damage the player actually lost
     */
    public int damagePlayer(int raw) {
        int amount = Math.max(0, raw);
        int blocked = (int) Math.round(amount * totalPlayerBlock());
        amount -= blocked;

        player.takeDamage(amount);
        say(String.format("You take %d damage%s", amount, blocked > 0 ? " (" + blocked + " blocked)" : ""));

        for (Gimmick g : gimmicks) {
            g.onPlayerDamaged(this, amount);
        }
        return amount;
    }

    /**
     * Heals the enemy, up to its maximum health.
     *
     * @param amount the health to restore
     * @return the health actually restored
     */
    public int healEnemy(int amount) {
        int before = enemy.getHealth();
        enemy.heal(Math.max(0, amount));
        int healed = enemy.getHealth() - before;
        say(enemy.getName() + " recovers " + healed + " health.");
        return healed;
    }

    /**
     * Makes the enemy block a fraction of damage until its next turn.
     *
     * @param fraction the share of damage blocked, 0 to 1
     */
    public void guardEnemy(double fraction) {
        enemyBlock = Math.max(0, Math.min(1, fraction));
    }

    // ----------------------------------------------------------------- buffs

    /**
     * Puts a timed effect on the player. It covers the rest of this round and
     * lasts the given number of rounds counting this one, so a skill with
     * {@code rounds = 2} used in round 3 is active through round 4. Applying a
     * buff with the same name again refreshes it instead of stacking.
     *
     * @param name   the buff's display name; must not be blank
     * @param type   what the buff does
     * @param amount the strength: a blocked fraction (0 to 1) for DEFENSE, or the
     *               extra damage as a fraction (0.5 is +50%) for ATTACK
     * @param rounds how many rounds it lasts; must be at least 1
     * @throws IllegalArgumentException if any argument is invalid
     */
    public void addPlayerBuff(String name, BuffType type, double amount, int rounds, Target t) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Buff name cannot be blank.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Buff type cannot be null.");
        }
        if (amount < 0 || (type == BuffType.DEFENSE && amount > 1)) {
            throw new IllegalArgumentException("Buff amount is out of range.");
        }
        if (rounds < 1) {
            throw new IllegalArgumentException("A buff must last at least one round.");
        }
        if (t != Target.PLAYER && type != BuffType.DAMAGE_OVER_TIME) {
            throw new IllegalArgumentException("Only damage over time can target the enemy for now.");
        }

        buffs.removeIf(b -> b.name().equals(name));
        buffs.add(new Buff(name, type, amount, rounds, t));

        if (type == BuffType.DEFENSE){
            say(name + ": you will block " + percent(amount) + " of damage for " + rounds + " turn" + (rounds == 1 ? "" : "s") + ".");
        }
        else if (type == BuffType.ATTACK){
            say(name + ": your damage is up " + percent(amount) + " for " + rounds + " turn" + (rounds == 1 ? "" : "s") + ".");
        }
        else if (type == BuffType.DAMAGE_OVER_TIME){
            say("You will deal " + amount + " damage for " + rounds + " turn" + (rounds == 1 ? "" : "s") + ".");

        }
                
    }

    private void applyDoT(Buff b){
        int damage = (int) Math.round(b.amount());
        if (b.target() == Target.PLAYER){
            player.takeDamage(damage);
        }
        else{
            enemy.takeDamage(damage);
            for (Gimmick g : gimmicks) g.onEnemyDamaged(this, damage, DamageSource.EFFECT);
        }
    }

    /** The share of incoming damage the player blocks, from Defend plus every DEFENSE buff. */
    private double totalPlayerBlock() {
        double getsThrough = 1 - playerBlock;
        for (Buff b : buffs) {
            if (b.type() == BuffType.DEFENSE) {
                getsThrough *= 1 - b.amount();
            }
        }
        return 1 - getsThrough;
    }

    /** The extra damage the player deals from every ATTACK buff (0.5 means +50%). */
    private double attackBonus() {
        double bonus = 0;
        for (Buff b : buffs) {
            if (b.type() == BuffType.ATTACK) {
                bonus += b.amount();
            }
        }
        return bonus;
    }

    /** Counts every buff down by one round and removes the ones that ran out. */
    private void tickBuffs() {
        for (ListIterator<Buff> it = buffs.listIterator(); it.hasNext(); ) {
            Buff b = it.next();
            if (b.type() == BuffType.DAMAGE_OVER_TIME) applyDoT(b);
            if (b.roundsLeft() <= 1) { it.remove(); say(b.name() + " wore off."); }
            else it.set(new Buff(b.name(), b.type(), b.amount(), b.roundsLeft() - 1, b.target()));
        }
    }

    // ---------------------------------------------------------------- output

    private void showStatus() {
        System.out.println("\nRound: " + round);
        System.out.println("Your health: " + TextUtils.colorizeString(String.valueOf(player.getHealth()), 0, 255, 0));
        System.out.println("Your \033[1mPower:\033[0m " + TextUtils.colorizeString(String.valueOf(player.getPower()), 0, 0, 255));
        System.out.println(enemy.getName() + "'s health: " + TextUtils.colorizeString(String.valueOf(enemy.getHealth()), 255, 0, 0));
        for (Buff b : buffs) {
            System.out.println(String.format("%s: %s %s, %d round%s left", b.name(),
                    b.type() == BuffType.DEFENSE ? percent(b.amount()) : 
                    b.type() == BuffType.ATTACK ? percent(b.amount()) : 
                    b.type == BuffType.DAMAGE_OVER_TIME ? (int) b.amount() : (int) b.amount(), 

                    b.type() == BuffType.DEFENSE ? "defense" : 
                    b.type() == BuffType.ATTACK ? "more damage" : 
                    b.type == BuffType.DAMAGE_OVER_TIME ? "points of damage over time" : "idk lolz",
                    b.roundsLeft(), b.roundsLeft() == 1 ? "" : "s"));
        }
        if (enemyBlock > 0) {
            System.out.println(enemy.getName() + " is guarding (" + percent(enemyBlock) + " blocked)");
        }
    }

    /** Prints a line of battle text. Gimmicks use this too. */
    public void say(String message) {
        System.out.println(message);
        
    }

    /** Prints a line with the typewriter effect. Override to change the pacing. */
    protected void dramatic(String message) {
        TextUtils.typewriterText(message + "\n", 20);
    }

    private static String percent(double fraction) {
        return Math.round(fraction * 100) + "%";
    }

    /**
     * Reads a whole number from the player, asking again until it is valid.
     * Blank lines are skipped, which also swallows the newline an earlier
     * {@code nextInt()} leaves behind.
     */
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException notANumber) {
                // fall through to the message below
            }
            System.out.println("Invalid input, try again.");
        }
    }
}
