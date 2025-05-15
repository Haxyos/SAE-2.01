package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Player;

/**
 * Sort permettant au joueur de regagner de la vie.
 * Ce sort est un sort personnel et ne peut être utilisé que par le lanceur sur lui-même.
 */
public class Heal extends Spell {




	/**
     * Constructeur du sort Heal.
     * Durée : 4 tours, Gain de mana : 10, Coût en mana : 30.
     */
    public Heal() {
		super(4, 10, 30);

	public Heal() {
		this.duration = 4;
		this.nbTurnLeft = 4;
		this.amount = 10;
		this.cost = 30;
	}


    
    /**
     * Applique un effet de soin à l'entité ciblée, augmentant ses points de vie jusqu'au maximum.
     *
     * @param on l'entité à soigner
     */
	public void applyEffect(Entity on) {
		int newHP = Math.min(on.getCurrentHP() + amount, on.getMaximumHP());
        on.setCurrentHP(newHP);
		
	}


	
	/**
	 * Indique que ce sort est un sort personnel (s'applique sur soi-même).
	 *
	 * @return true
	 */
	@Override
	public boolean isSelfSpell() {
		
		return true;
	}
	
	
	 @Override
	    public String getName() {
	        return "Heal";
	    }
}
