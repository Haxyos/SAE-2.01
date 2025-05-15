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
        super(0, 0, 0, 0, new ArrayList<>());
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

    }
        /**
         * @return
         */
    public String asJSON() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("HP", currentHP);
        json.put("Armor", armor);
        json.put("Attack", attack);
        return  json.toString();
    }

    @Override
    public String toString() {
        return "Monster: " + name + '\'' +
                "HP: [" + currentHP +
                "/" + maximumHP + "]" +
                ", ARM: " + armor +
                ", ATT: " + attack +
                ", [" + effects +
                ']';
    }


}
