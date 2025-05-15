package iut.gon.sae2.entity;
import iut.gon.sae2.json.JSONObject;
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
        Number hp = json.getNumber("HP");
        Number armor = json.getNumber("Armor");
        Number attack = json.getNumber("Attack");

        monster.setName(name);
        monster.setCurrentHP((Integer) hp);
        monster.setMaximumHP((Integer) hp);
        monster.setArmor((Integer) armor);
        monster.setAttack((Integer) attack);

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
