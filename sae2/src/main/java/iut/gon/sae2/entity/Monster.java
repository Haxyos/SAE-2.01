package iut.gon.sae2.entity;
import iut.gon.sae2.spell.Spell;

import java.util.List;

/**
 * 
 */
public class Monster extends Entity {

    private String name;

    public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	/**
     * Default constructor
     */
    public Monster(String name) {
        super(0, 0, 0, 0, null);
        this.name = name;
    }


    /**
     * @param json
     */
    public static void createMonsterFromJSON(JSONObject json) {
        // TODO implement here
    }

    /**
     * @return
     */
    public String asJSON() {
        // TODO implement here
        return "";
    }

}
