package iut.gon.sae2.entity;
import java.util.*;

import iut.gon.sae2.spell.*;

/**
 * 
 */
public class Player extends Entity {

    private int currentMana;
    private final int maximumMana;
    private final List<Spell> spells = Arrays.asList(
            new Heal(),
            new Poison(),
            new ManaGain(),
            new Strenght(),
            new Shield()

    );

    /**
     * Default constructor
     */
    public Player() {
        super(100, 100, 20, 20, null);

        this.maximumMana = 100;
        this.currentMana = maximumMana;
    }
    
    
    /**
     * Lance un sort sur une entité cible ou sur soi-même si c'est un sort personnel.
     *
     * @param spell le sort à lancer
     * @param target la cible du sort
     */
    public void castSpell(Spell spell, Entity target) {
        currentMana -= spell.getCost();
        if(spell.isSelfSpell()) {
            spell.apply(this);
        } else {
            spell.apply(target);
        }


    }

    
    /**
     * Retourne le mana actuel du joueur.
     *
     * @return mana courant
     */
	public int getCurrentMana() {
		return currentMana;
	}

	
	/**
	 * Augmente le mana actuel du joueur.
	 *
	 * @param gain la quantité de mana à ajouter
	 */
    public void manaGain(int gain) {
        this.currentMana = Math.min(this.currentMana, maximumMana);
    }

    
    /**
     * Retourne le mana maximum du joueur.
     *
     * @return mana maximum
     */
	public int getMaximumMana() {
		return maximumMana;
	}


	/**
	 * Retourne la liste des sorts connus par le joueur.
	 *
	 * @return liste des sorts
	 */
	public List<Spell> getSpells() {
		return spells;
	}

	public void setSpells(List<Spell> spells) {
		this.spells = spells;
	}
    

}
