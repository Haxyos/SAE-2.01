package iut.gon.sae2.entity;

import iut.gon.sae2.spell.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void testDefaultConstructor() {
        Player player = new Player();

        assertEquals(100, player.getCurrentHP());
        assertEquals(100, player.getMaximumHP());
        assertEquals(20, player.getAttack());
        assertEquals(20, player.getArmor());
        assertEquals(100, player.getMaximumMana());
        assertEquals(100, player.getCurrentMana());
        assertEquals(new ArrayList<>(),player.getEffects());
        assertNotNull(player.getSpells());
        assertEquals(5, player.getSpells().size());
    }

    @Test
    void testManaGain() {
        Player player = new Player();

        player.manaGain(30);
        assertEquals(100, player.getCurrentMana());

        player.manaGain(80);
        assertEquals(100, player.getCurrentMana()); // Peut dépasser le maximum
    }

    @Test
    void testCastSpellOnSelf() {
        Player player = new Player();
        Spell heal = new Heal();

        player.manaGain(heal.getCost());
        player.castSpell(heal, null);

        assertEquals(100, player.getCurrentHP()); // HP déjà au maximum
        assertEquals(100 - heal.getCost(), player.getCurrentMana());
    }

    @Test
    void testCastSpellOnTarget() {
        Player player = new Player();
        Entity target = new Entity(100, 100, 10, 10, new ArrayList<>()) {};
        Spell poison = new Poison();
        Spell shield = new Shield();

        player.castSpell(poison, target);

        assertEquals(100, target.getCurrentHP()); // Le poison n'a pas encore été appliqué
        //assertEquals(1, target.getEffects().size() );
        assertEquals(100 - poison.getCost(), player.getCurrentMana());


        player.castSpell(shield, target);

        assertEquals(20, player.getArmor()); // Le bouclier n'a pas encore été appliqué
        assertEquals(100 -poison.getCost() - shield.getCost(), player.getCurrentMana());
    }

    @Test
    void testGetSpells() {
        Player player = new Player();

        assertNotNull(player.getSpells());
        assertEquals(5, player.getSpells().size());
        assertTrue(player.getSpells().get(2) instanceof ManaGain);
        assertTrue(player.getSpells().get(0) instanceof Heal);
    }
}