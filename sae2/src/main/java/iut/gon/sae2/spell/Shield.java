package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * 
 */
public class Shield extends Spell {



    

    public Shield() {
		super(3, 10, 25);
		// TODO Auto-generated constructor stub
	}



	/**
     * @return
     */
    public boolean isSelfSpell() {
		return true;
	}



	@Override
	public void applyEffect(Entity on) {
		int armor = on.getArmor();
		on.setArmor(armor+amount);
		
		
	}

    
}
