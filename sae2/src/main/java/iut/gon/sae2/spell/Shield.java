package iut.gon.sae2.spell;

/**
 * 
 */
public class Shield extends Spell {

    /**
     * Default constructor
     */
    public Shield() {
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
        return false;
    }
}
