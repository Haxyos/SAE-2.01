package iut.gon.sae2.entity;
import iut.gon.sae2.spell.Spell;

import java.util.*;

/**
 * 
 */
public class Player extends Entity {

    private int currentMana;
    private int maximumMana;
    private List<Spell> spells;

    /**
     * Default constructor
     */
    public Player(int currentHP, int maximumHP, int armor, int attack, List<Spell> effects, int currentMana, int maximumMana, List<Spell> spells) {
        super(currentHP, maximumHP, armor, attack, effects);
        this.currentMana = currentMana;
        this.maximumMana = maximumMana;
        this.spells = spells;
    }

    /**
     * @param spell 
     * @param target
     */
    public void castSpell(Spell spell, Entity target) {
        // TODO implement here
    }

}
