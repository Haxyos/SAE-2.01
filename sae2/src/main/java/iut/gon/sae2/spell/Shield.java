package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * Sort défensif qui augmente temporairement l'armure du lanceur.
 */
public class Shield extends Spell {



    
	/**
     * Constructeur du sort Shield.
     * Durée : 3 tours, Gain d'armure : 10, Coût en mana : 25.
     */
    public Shield() {
		this.duration = 3;
		this.amount = 10;
		this.cost = 25;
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
     * Applique l'effet du sort en augmentant l'armure de l'entité.
     *
     * @param on l'entité cible
     */
	public void applyEffect(Entity on) {
		int armor = on.getArmor();
		on.setArmor(armor+amount);
		
		
	}
	
	 @Override
	    public String getName() {
	        return "Shield";
	    }
    
}
