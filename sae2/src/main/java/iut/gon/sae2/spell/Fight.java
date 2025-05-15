package iut.gon.sae2.spell;

import iut.gon.sae2.entity.Entity;
import iut.gon.sae2.entity.Monster;
import iut.gon.sae2.entity.Player;

/**
 * Gère un combat entre un joueur et un monstre, incluant les tours et les actions possibles.
 */
public class Fight {

     private final Player player;
     private final Monster monster;
     
     
     /**
      * Crée un combat entre un joueur et un monstre.
      *
      * @param player le joueur
      * @param monster le monstre
      */
    public Fight( Player player ,Monster monster ) {
    	this.player = player;
    	this.monster = monster;
    }

  

    /**
     * Effectue un tour de combat : le joueur attaque ou lance un sort, puis le monstre attaque s'il est encore en vie.
     *
     * @param spell le sort que le joueur souhaite lancer, ou null pour une attaque normale
     * @return l'entité gagnante si le combat se termine, ou null si le combat continue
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
     * Applique les effets actifs des entités et vérifie l'état du combat.
     *
     * @return l'entité gagnante si le combat se termine, ou null si le combat continue
     */
    public Entity newTurn() {
    	player.applyActiveEffects();
        monster.applyActiveEffects();

        if (player.isDead()) return monster;
        if (monster.isDead()) return player;

        return null;
    }

}
