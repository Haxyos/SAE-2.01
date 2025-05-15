package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Monster;
import iut.gon.sae2.entity.Player;

/**
 * 
 */
public class Poison extends Spell {

    /**
     * Default constructor
     */

    /**
     * @param on
     */
   

    /**
     * @return
     */
    public  boolean isSelfSpell() {
    	return false;
    }

	public Poison() {
		this.duration = 4;
		this.amount = 20;
		this.cost = 25;
		
	}

	@Override
	public void applyEffect(Entity on) {
		int newHP = on.getCurrentHP() - amount;
        on.setCurrentHP(Math.max(0, newHP)); // éviter les HP négatifs
		
	}

   
}
