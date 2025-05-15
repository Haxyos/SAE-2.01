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

    /**
     * Applique l'effet du sort sur une entité cible si possible.
     * Le sort est appliqué uniquement s'il reste des tours de durée.
     *
     * @param on l'entité sur laquelle appliquer le sort
     * @return true si le sort a été appliqué, false sinon (entité nulle ou sort expiré)
     */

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