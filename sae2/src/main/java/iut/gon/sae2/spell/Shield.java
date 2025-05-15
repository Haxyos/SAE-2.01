package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * 
 */
public class Shield extends Spell {



    

    public Shield() {
		this.duration = 3;
		this.amount = 10;
		this.cost = 25;
	}



	/**
     * @return
     */
    public boolean isSelfSpell() {
		return true;
	}




	public void applyEffect(Entity on) {
		int armor = on.getArmor();
		on.setArmor(armor+amount);
		
		
	}

    
}
