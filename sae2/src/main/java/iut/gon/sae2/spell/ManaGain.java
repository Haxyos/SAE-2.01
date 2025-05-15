package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * 
 */
public class ManaGain extends Spell {

   
    


    public ManaGain() {
		super(4, 20, 30);
	}



	/**
     * @return
     */
    public boolean isSelfSpell() {
		return true;
	}


	@Override
	public void applyEffect(Entity on) {
		 Player player = (Player) on;
		    int newMana = Math.min(player.getCurrentMana() + amount, player.getMaximumMana());
		    player.setCurrentMana(newMana);
		
	}

 
}
