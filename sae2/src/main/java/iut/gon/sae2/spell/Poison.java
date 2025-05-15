package iut.gon.sae2.spell;

/**
 * 
 */
public class Poison extends Spell {

    /**
     * Default constructor
     */
    public Poison() {
    }

    /**
     * @param on
     */
    public abstract void specificEffect(Entity on);

    /**
     * @return
     */
    public abstract boolean isSelfSpell();

    @Override
    public boolean isSpecificEffect() {
        return true;
    }
}
