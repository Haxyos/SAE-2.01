package iut.gon.sae2.spell;


import iut.gon.sae2.entity.Entity;

import java.util.*;

import iut.gon.sae2.entity.Entity;

/**
 * 
 */
public abstract class Spell {

      protected final int duration;
      protected int nbTurnLeft;
      protected int amount;
      protected int cost;
	
	
	
    public Spell(int duration , int nbTurnLeft , int amount , int cost ) {
    	this.duration = duration;
    	this.nbTurnLeft = nbTurnLeft;
    	this.amount = amount;
    	this.cost = cost;
    	
    }



    public boolean apply(Entity on) {
        if(on == null) {
        	return false;
        }
        if(nbTurnLeft <=0) {
        	return false;
        }
        applyEffect(on);
        nbTurnLeft --;
        return true;
    }

    /**
     * @param on
     */
    public void applyEffect() {
        for (Spell effect : effects) {
            if(effect.isSpecificEffect()) {
                effect.specificEffect(this);
            }
            effect.apply(this);
        }
    }
    /**
     * @return
     */
    public abstract boolean isSelfSpell();


    public int getNbTurnLeft() {
        return nbTurnLeft;
    }

    public int getCost() {
        return cost;
    }

    public void reset() {
        nbTurnLeft = duration;
    }
    
    

}