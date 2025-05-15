
import java.util.*;

/**
 * 
 */
public class Strenght extends Spell {

    /**
     * Default constructor
     */
    public Strenght() {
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
