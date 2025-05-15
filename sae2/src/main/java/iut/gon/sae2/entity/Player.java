package iut.gon.sae2.entity;
import java.util.*;

import iut.gon.sae2.spell.Spell;

/**
 * 
 */
public class Player extends Entity {

    private int currentMana;
    private final int maximumMana;
    private List<Spell> spells;

    /**
     * Default constructor
     */
    public Player() {
        super(100, 100, 20, 20, null);

        this.maximumMana = 100;
    }

    public void castSpell(Spell spell, Entity target) {
        currentMana -= spell.getCost();
        if(spell.isSelfSpell()) {
            spell.apply(this);
        } else {
            spell.apply(target);
        }


    }

	public int getCurrentMana() {
		return currentMana;
	}

	public void manaLost(int cost) {
		this.currentMana -= cost;
	}

    public void manaGain(int gain) {
        this.currentMana += gain;
    }

	public int getMaximumMana() {
		return maximumMana;
	}


	public List<Spell> getSpells() {
		return spells;
	}

	public void setSpells(List<Spell> spells) {
		this.spells = spells;
	}
    

}
