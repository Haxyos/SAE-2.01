package iut.gon.sae2.entity;
import java.util.*;

import iut.gon.sae2.spell.Spell;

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

    public int getCurrentMana() {
        return currentMana;
    }

    public void setCurrentMana(int currentMana) {
        this.currentMana = currentMana;
    }

    public int getMaximumMana() {
        return maximumMana;
    }

    public void setMaximumMana(int maximumMana) {
        this.maximumMana = maximumMana;
    }

    public List<Spell> getSpells() {
        return spells;
    }

    public void setSpells(List<Spell> spells) {
        this.spells = spells;
    }

    /**
     * @param spell 
     * @param target
     */
    public void castSpell(Spell spell, Entity target) {
        // TODO implement here
    }

	public int getCurrentMana() {
		return currentMana;
	}

	public void setCurrentMana(int currentMana) {
		this.currentMana = currentMana;
	}

	public int getMaximumMana() {
		return maximumMana;
	}

	public void setMaximumMana(int maximumMana) {
		this.maximumMana = maximumMana;
	}

	public List<Spell> getSpells() {
		return spells;
	}

	public void setSpells(List<Spell> spells) {
		this.spells = spells;
	}
    

}
