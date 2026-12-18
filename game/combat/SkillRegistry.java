package combat;

import java.util.HashMap;
import java.util.Map;

/**
 * Holds every skill definition in the game, looked up by id.
 *
 * <p>Saves store skill ids, and this registry turns an id back into a
 * {@link Skill} when a save is loaded. Register every skill once at startup,
 * before creating or loading a player, just like {@code ItemRegistry}.
 */
public final class SkillRegistry {
    private static final Map<String, Skill> SKILLS = new HashMap<>();

    private SkillRegistry() {}

    /**
     * Adds a skill definition.
     *
     * @param skill the skill to register
     * @throws IllegalArgumentException if a skill with the same id is already registered
     */
    public static void register(Skill skill) {
        if (SKILLS.putIfAbsent(skill.getId(), skill) != null) {
            throw new IllegalArgumentException("Duplicate skill id: " + skill.getId());
        }
    }

    /**
     * Looks up a skill by id.
     *
     * @param id the skill id
     * @return the matching skill
     * @throws IllegalArgumentException if no skill has that id
     */
    public static Skill get(String id) {
        Skill skill = SKILLS.get(id);
        if (skill == null) {
            throw new IllegalArgumentException("Unknown skill id: " + id);
        }
        return skill;
    }
}
