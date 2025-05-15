
import iut.gon.sae2.spell.Spell;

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

}
