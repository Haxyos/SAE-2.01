package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;

/**
 * 
 */
public class Strenght extends Spell {

    /**
     * Default constructor
     */
    public Strenght() {
        super(1, 1, 1, 1);
    }

    /**
     * @param on
     */
    public void specificEffect(Entity on) {

    }

    /**
     * @return
     */
    public boolean isSelfSpell() {
        return true;
    }

    @Override
    public boolean isSpecificEffect() {
        return false;
    }
}
