package iut.gon.sae2.entity;

import iut.gon.sae2.spell.Heal;
import iut.gon.sae2.spell.Poison;
import iut.gon.sae2.spell.Shield;
import iut.gon.sae2.spell.Spell;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EntityTest {

    @Test
    public void testEntityInitialization() {
        List<Spell> effects = new ArrayList<>();
        Entity entity = new Entity(100, 150, 10, 20, effects) {};

        assertEquals(100, entity.getCurrentHP());
        assertEquals(150, entity.getMaximumHP());
        assertEquals(10, entity.getArmor());
        assertEquals(20, entity.getAttack());
        assertEquals(effects, entity.getEffects());
    }

    @Test
    public void testSettersAndGetters() {
        Entity entity = new Entity(0, 0, 0, 0, null) {};

        entity.setCurrentHP(120);
        entity.setMaximumHP(200);
        entity.setArmor(15);
        entity.setAttack(25);

        assertEquals(120, entity.getCurrentHP());
        assertEquals(200, entity.getMaximumHP());
        assertEquals(15, entity.getArmor());
        assertEquals(25, entity.getAttack());
    }

    @Test
    public void testAttack() {
        Entity attacker = new Entity(100, 100, 10, 30, null) {};
        Entity defender = new Entity(100, 100, 20, 10, null) {};

        attacker.attack(defender);

        assertEquals(90, defender.getCurrentHP()); // 30 (attack) - 20 (armor) = 10 damage
    }

    @Test
    public void testIsAliveAndIsDead() {
        Entity entity = new Entity(10, 100, 0, 0, null) {};
        assertTrue(entity.isAlive());
        assertFalse(entity.isDead());

        entity.setCurrentHP(0);
        assertFalse(entity.isAlive());
        assertTrue(entity.isDead());
    }

    @Test
    public void testAddEffects() {
        Entity entity = new Entity(100, 100, 10, 20, new ArrayList<>()) {};
        Spell spell = new Shield();

        entity.addEffects(spell);

        assertEquals(1, entity.getEffects().size());
        assertEquals(spell, entity.getEffects().get(0));
    }

    @Test
    public void testApplyActiveEffects() {
        Spell spell = new Poison();

        List<Spell> effects = new ArrayList<>();
        effects.add(spell);

        Entity entity = new Entity(50, 100, 10, 20, effects) {};
        entity.applyActiveEffects();

        assertEquals(45, entity.getCurrentHP()); // 50 - 5 = 45
        assertEquals(2, spell.getNbTurnLeft()); // Remaining turns reduced
    }
}