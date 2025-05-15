
import iut.gon.sae2.spell.Spell;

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

}
