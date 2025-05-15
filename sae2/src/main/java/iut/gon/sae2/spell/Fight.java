package iut.gon.sae2.spell;

import iut.gon.json.JSONObject;
import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Monster;
import iut.gon.sae2.entity.Player;

import static iut.gon.sae2.entity.Monster.createMonsterFromJSON;

/**
 * 
 */
public class Fight {

     private final Player player;
     private final Monster monster= new Monster("");
     
    public Fight( Player player ) {
    	this.player = player;
    	createMonsterFromJSON(new JSONObject(), monster);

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
