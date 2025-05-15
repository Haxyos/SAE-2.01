package iut.gon.sae2.entity;

import iut.gon.sae2.json.JSONObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonsterTest {

    @Test
    void testConstructor() {
        Monster monster = new Monster("Goblin");

        assertEquals("Goblin", monster.getName());
        assertEquals(0, monster.getCurrentHP());
        assertEquals(0, monster.getMaximumHP());
        assertEquals(0, monster.getArmor());
        assertEquals(0, monster.getAttack());
        assertNotNull(monster.getEffects());
        assertTrue(monster.getEffects().isEmpty());
    }

    @Test
    void testSetName() {
        Monster monster = new Monster("Goblin");
        monster.setName("Orc");

        assertEquals("Orc", monster.getName());
    }

    @Test
    void testCreateMonsterFromJSON() {
        JSONObject json = new JSONObject();
        json.put("name", "Dragon");
        json.put("HP", 200);
        json.put("Armor", 50);
        json.put("Attack", 80);

        Monster monster = new Monster("Placeholder");
        Monster.createMonsterFromJSON(json, monster);

        assertEquals("Dragon", monster.getName());
        assertEquals(200, monster.getCurrentHP());
        assertEquals(200, monster.getMaximumHP());
        assertEquals(50, monster.getArmor());
        assertEquals(80, monster.getAttack());
        assertNotNull(monster.getEffects());
        assertTrue(monster.getEffects().isEmpty());
    }

    @Test
    void testAsJSON() {
        Monster monster = new Monster("Troll");
        monster.setCurrentHP(150);
        monster.setMaximumHP(150);
        monster.setArmor(30);
        monster.setAttack(40);

        String json = monster.asJSON();
        System.out.println("HP Actuel du monstre : " + monster.getCurrentHP());
        System.out.println("HP Max du monstre : " + monster.getMaximumHP());

        assertNotNull(json);
        assertTrue(json.contains("\"name\":\"Troll\""));
        assertTrue(json.contains("\"HP\":150"));
        assertTrue(json.contains("\"Armor\":30"));
        assertTrue(json.contains("\"Attack\":40"));
    }

    @Test
    void testToString() {
        Monster monster = new Monster("Zombie");
        monster.setCurrentHP(50);
        monster.setMaximumHP(100);
        monster.setArmor(10);
        monster.setAttack(20);

        String result = monster.toString();

        assertTrue(result.contains("Monster: Zombie"));
        assertTrue(result.contains("HP: [50/100]"));
        assertTrue(result.contains("ARM: 10"));
        assertTrue(result.contains("ATT: 20"));
    }
}