package iut.gon.sae2.entity;
import java.util.*;

import iut.gon.sae2.spell.*;

/**
 * 
 */
public class Player extends Entity {

    private int currentMana;
    private final int maximumMana;
    private final List<Spell> spells = Arrays.asList(
            new Heal(),
            new Poison(),
            new ManaGain(),
            new Strenght(),
            new Shield()

    );

    /**
     * Default constructor
     */
    public Player() {
        super(100, 100, 20, 20, null);

        this.maximumMana = 100;
        this.currentMana = maximumMana;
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

    public void manaGain(int gain) {
        this.currentMana = Math.min(this.currentMana, maximumMana);
    }

	public int getMaximumMana() {
		return maximumMana;
	}


	public List<Spell> getSpells() {
		return spells;
	}

    

}
