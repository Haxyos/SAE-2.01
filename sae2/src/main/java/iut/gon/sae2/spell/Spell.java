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
      protected final int amount;
      protected final int cost;
	
	
	
    public Spell(int duration , int amount , int cost ) {
    	this.duration = duration;
    	this.nbTurnLeft = duration;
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
     * @return
     */
    public abstract boolean isSelfSpell();
    
    
    public abstract void applyEffect(Entity on);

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