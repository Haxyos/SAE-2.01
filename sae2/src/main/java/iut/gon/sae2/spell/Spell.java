package iut.gon.sae2.spell;

/**
 * 
 */
public abstract class Spell {

    /**
     * Default constructor
     */
    public Spell() {
    }

    /**
     * 
     */
    protected int {readOnly} duration;

    /**
     * 
     */
    protected int nbTurnLeft;

    /**
     * 
     */
    protected int amount;

    /**
     * 
     */
    protected int cost;

    /**
     * @param on 
     * @return
     */
    public boolean apply(Entity on) {
        // TODO implement here
        return false;
    }

    /**
     * @param on
     */
    public abstract void specificEffect(Entity on);

    /**
     * @return
     */
    public abstract boolean isSelfSpell();

}
