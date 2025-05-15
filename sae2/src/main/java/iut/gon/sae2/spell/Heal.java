package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;

/**
 * 
 */
public class Heal extends Spell {

    /**
     * Default constructor
     */
    public Heal() {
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
