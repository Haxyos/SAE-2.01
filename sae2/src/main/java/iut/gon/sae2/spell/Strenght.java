package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * Sort qui augmente temporairement la puissance d'attaque du lanceur.
 */
public class Strenght extends Spell {



	/**
     * Constructeur du sort Strenght.
     * Durée : 1 tour, Bonus d'attaque : 20, Coût en mana : 30.
     */
    public Strenght() {
		this.duration = 1;
		this.amount = 20;
		this.cost = 30;
	}

	
    /**
     * Indique que ce sort s'applique sur le lanceur lui-même.
     *
     * @return true, car c'est un sort personnel
     */
    public boolean isSelfSpell() {
        return true;
    }


    /**
     * Applique l'effet du sort en augmentant l'attaque de l'entité.
     *
     * @param on l'entité cible
     */
	@Override
	public void applyEffect(Entity on) {
		int attack = on.getAttack();
		on.setAttack(attack+amount);
		
	}
	
	 @Override
	    public String getName() {
	        return "Strenght";
	    }
    
   
}
