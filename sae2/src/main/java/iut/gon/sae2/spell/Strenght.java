package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * 
 */
public class Strenght extends Spell {




    public Strenght() {
		this.duration = 1;
		this.amount = 20;
		this.cost = 30;
	}

	
    public boolean isSelfSpell() {
        return true;
    }


	@Override
	public void applyEffect(Entity on) {
		int attack = on.getAttack();
		on.setAttack(attack+amount);
		
	}

    
   
}
