package iut.gon.sae2.entity;
import iut.gon.json.JSONObject;
import iut.gon.sae2.spell.Spell;

import java.util.ArrayList;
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

    public void setName(String name) {
        this.name = name;
    }

    /**
     * @param json
     */
    public static void createMonsterFromJSON(JSONObject json, Monster monster) {
        String name = json.getString("name");
        int hp = json.getNumber("HP").intValue();
        int armor = json.getNumber("Armor").intValue();
        int attack = json.getNumber("Attack").intValue();

        monster.setName(name);
        monster.setCurrentHP(hp);
        monster.setMaximumHP(hp);
        monster.setArmor(armor);
        monster.setAttack(attack);
        monster.effects = new ArrayList<>(); // Initialisation de la liste des effets

    }
        /**
         * @return
         */
    public String asJSON() {
        // TODO implement here
        return "";
    }

}
