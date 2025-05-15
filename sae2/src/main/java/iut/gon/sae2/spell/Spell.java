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
     * Indique si le sort est un sort d'autosoins (s'applique sur soi-même).
     *
     * @return true si le sort est un sort d'autosoins, false sinon
     */
    public abstract boolean isSelfSpell();

    
    
    
    
    
    
    /**
     * Applique l'effet spécifique du sort sur l'entité donnée.
     *
     * @param on l'entité cible sur laquelle appliquer l'effet
     */
    public abstract void applyEffect(Entity on);
    
    
    /**
     * Retourne le nombre de tours restant pour que le sort soit actif.
     *
     * @return nombre de tours restants
     */
    public int getNbTurnLeft() {
        return nbTurnLeft;
    }

    
    
    /**
     * Retourne le coût en mana pour lancer le sort.
     *
     * @return coût du sort
     */
    public int getCost() {
        return cost;
    }
    
    
    public abstract String getName();





}