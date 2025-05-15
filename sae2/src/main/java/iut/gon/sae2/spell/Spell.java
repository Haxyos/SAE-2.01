package iut.gon.sae2.spell;




import iut.gon.sae2.entity.Entity;

import java.util.*;

import iut.gon.sae2.entity.Entity;

/**
 *
 */
public abstract class Spell {

    protected int duration;
    protected int nbTurnLeft;
    protected int amount;
    protected int cost;


    public boolean apply(Entity on) {
        System.out.println("ok");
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





}