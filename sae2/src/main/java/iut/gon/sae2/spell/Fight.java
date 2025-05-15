package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Monster;
import iut.gon.sae2.entity.Player;

/**
 * 
 */
public class Fight {

     private final Player player;
     private final Monster monster;
     
    public Fight( Player player ,Monster monster ) {
    	this.player = player;
    	this.monster = monster;
    }

  

    /**
     * @param spell 
     * @return
     */
    public Entity turn(Spell spell) {
    	if(spell == null) {
    		player.attack(monster);
    	}else {
    		 if (player.getCurrentMana() >= spell.getCost()) {
                 player.castSpell(spell, monster);

                 if (spell.isSelfSpell()) {
                     spell.apply(player);
                     player.addEffects(spell);
                 } else {
                     spell.apply(monster);
                     monster.addEffects(spell);
                 }
             } else {
                 //quand il y a pas assez de mana
                 player.attack(monster);
             }
    	}
    	if (monster.isDead()) return player;
    	monster.attack(player);
    	if (player.isDead()) return monster;
    	return null;
        
    }

    /**
     * @return
     */
    public Entity newTurn() {
    	player.applyActiveEffects();
        monster.applyActiveEffects();

        if (player.isDead()) return monster;
        if (monster.isDead()) return player;

        return null;
    }

}
