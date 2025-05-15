package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Monster;
import iut.gon.sae2.entity.Player;

/**
 * Sort offensif qui inflige des dégâts à la cible pendant plusieurs tours.
 */
public class Poison extends Spell {
	
	
	/**
     * Constructeur du sort Poison.
     * Durée : 4 tours, Dégâts par tour : 20, Coût en mana : 25.
     */
   public Poison() {
		super(4, 20, 25);
		
	}
   
   
   
   /**
    * Indique que ce sort ne s'applique pas sur le lanceur lui-même.
    *
    * @return false, car c'est un sort offensif
    */
    public  boolean isSelfSpell() {
    	return false;
    }

	
    /**
     * Applique l'effet de poison à la cible, en réduisant ses points de vie.
     *
     * @param on l'entité cible
     */
	public Poison() {
		this.duration = 4;
		this.amount = 20;
		this.cost = 25;
		
	}

	@Override
	public void applyEffect(Entity on) {
		int damage = amount;
        int newHP = Math.max(0, on.getCurrentHP() - damage);
        on.setCurrentHP(newHP);
		
	}
	
	 @Override
	    public String getName() {
	        return "Poison";
	    }
   
}
