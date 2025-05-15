package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Monster;
import iut.gon.sae2.entity.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FightTest {

    @Test
    void testPlayerWinsWithAttack() {
        Player player = new Player();
        Monster monster = new Monster("TestMonster");
        Fight fight = new Fight(player);

        // Simuler un tour où le joueur attaque
        Entity result = fight.turn(null);

        assertNull(result); // Le combat continue
        assertTrue(monster.getCurrentHP() < monster.getMaximumHP()); // Le monstre a subi des dégâts
    }

    @Test
    void testPlayerWinsWithSpell() {
        Player player = new Player();
        Monster monster = new Monster("TestMonster");
        Fight fight = new Fight(player);
        Spell poison = new Poison();

        player.manaGain(poison.getCost());
        Entity result = fight.turn(poison);

        assertNull(result); // Le combat continue
        assertTrue(monster.getCurrentHP() < monster.getMaximumHP()); // Le monstre a subi des dégâts
        assertEquals(100 - poison.getCost(), player.getCurrentMana());
    }

    @Test
    void testMonsterWins() {
        Player player = new Player();
        Monster monster = new Monster("TestMonster");
        Fight fight = new Fight(player);

        // Simuler plusieurs tours jusqu'à ce que le joueur meure
        while (player.getCurrentHP() > 0) {
            fight.turn(null);
        }

        assertTrue(player.isDead());
        assertFalse(monster.isDead());
    }

    @Test
    void testNewTurnAppliesEffects() {
        Player player = new Player();
        Monster monster = new Monster("TestMonster");
        Fight fight = new Fight(player);
        Spell poison = new Poison();

        player.manaGain(poison.getCost());
        fight.turn(poison);

        // Simuler un nouveau tour
        Entity result = fight.newTurn();

        assertNull(result); // Le combat continue
        assertTrue(monster.getCurrentHP() < monster.getMaximumHP()); // L'effet de poison est appliqué
    }
}