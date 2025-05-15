
import iut.gon.sae2.spell.Spell;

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

}
