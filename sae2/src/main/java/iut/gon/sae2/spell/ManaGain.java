package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * Sort permettant au joueur de regagner du mana.
 * Ce sort est un sort personnel et ne peut être utilisé que par le lanceur sur lui-même.
 */
public class ManaGain extends Spell {

   
    

	/**
     * Constructeur du sort ManaGain.
     * Durée : 4 tours, Gain de mana : 20, Coût en mana : 30.
     */
    public ManaGain() {
		this.duration = 4;
		this.amount = 20;
		this.cost = 30;
	}



    /**
     * Indique que le sort s'applique sur le lanceur lui-même.
     *
     * @return true, car c'est un sort personnel
     */
    public boolean isSelfSpell() {
		return true;
	}


    /**
     * Applique l'effet du sort : rend du mana au joueur.
     *
     * @param on l'entité cible (doit être un Player)
     */
	public void applyEffect(Entity on) {
		 Player player = (Player) on;
		 int manaToAdd = Math.min(amount, player.getMaximumMana() - player.getCurrentMana());
		 player.manaGain(manaToAdd);
		
	}
	 @Override
	    public String getName() {
	        return "ManaGain";
	    }
 
}
