package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SpellTest {

    // Classe concrète pour tester la classe abstraite Spell
    static class TestSpell extends Spell {
        public TestSpell(int duration, int amount, int cost) {
            this.duration = duration;
            this.nbTurnLeft = duration;
            this.amount = amount;
            this.cost = cost;
        }

        @Override
        public boolean isSelfSpell() {
            return false;
        }

        @Override
        public void applyEffect(Entity on) {
            on.setCurrentHP(Math.max(0, on.getCurrentHP() - amount));
        }

        @Override
        public String getName() {
            return "";
        }
    }

    @Test
    void testApplyEffect() {
        Entity entity = new Entity(100, 100, 10, 20, new ArrayList<>()) {};
        Spell spell = new TestSpell(3, 10, 20);

        boolean result = spell.apply(entity);

        assertTrue(result);
        assertEquals(90, entity.getCurrentHP());
        assertEquals(2, spell.getNbTurnLeft());
    }

    @Test
    void testApplyEffectWithNullEntity() {
        Spell spell = new TestSpell(3, 10, 20);

        boolean result = spell.apply(null);

        assertFalse(result);
        assertEquals(3, spell.getNbTurnLeft());
    }

    @Test
    void testApplyEffectWhenNbTurnLeftIsZero() {
        Entity entity = new Entity(100, 100, 10, 20, new ArrayList<>()) {};
        Spell spell = new TestSpell(3, 10, 20);

        spell.nbTurnLeft = 0; // Simuler un sort expiré
        boolean result = spell.apply(entity);

        assertFalse(result);
        assertEquals(100, entity.getCurrentHP());
    }

    @Test
    void testGetCost() {
        Spell spell = new TestSpell(3, 10, 20);

        assertEquals(20, spell.getCost());
    }

    @Test
    void testGetName() {
        Spell spell = new TestSpell(3, 10, 20) {
            @Override
            public String getName() {
                return "TestSpell";
            }
        };

        assertEquals("TestSpell", spell.getName());
    }
}