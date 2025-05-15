package iut.gon.sae2;

import java.util.*;

/**
 * 
 */
public abstract class Entity {

    /**
     * Default constructor
     */
    public Entity() {
    }

    /**
     * 
     */
    protected int currentHP;

    /**
     * 
     */
    protected int maximumHP;

    /**
     * 
     */
    protected int armor;

    /**
     * 
     */
    protected int attack;

    /**
     * 
     */
    protected List<Spell> effects;

    /**
     * @param other
     */
    public void attack(Entity other) {
        // TODO implement here
    }

    /**
     * 
     */
    public void isAlive() {
        // TODO implement here
    }

    /**
     * 
     */
    public void isDead() {
        // TODO implement here
    }

}
