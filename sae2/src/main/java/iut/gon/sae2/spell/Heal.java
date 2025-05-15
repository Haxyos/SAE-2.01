package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * 
 */
public class Heal extends Spell {

 



    public Heal() {
		super(4, 10, 30);
	}


	@Override
	public void applyEffect(Entity on) {
		int newHP = Math.min(on.getCurrentHP() + amount, on.getMaximumHP());
        on.setCurrentHP(newHP);
		
	}


	@Override
	public boolean isSelfSpell() {
		
		return true;
	}
}
