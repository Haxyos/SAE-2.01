package iut.gon.sae2.spell;

/**
 * 
 */
public class ManaGain extends Spell {

    /**
     * Default constructor
     */
    public ManaGain() {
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
