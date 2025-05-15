package iut.gon.sae2.entity;
import iut.gon.sae2.spell.Spell;

import java.util.*;

/**
 * 
 */
public abstract class Entity {

    protected int currentHP;
    protected int maximumHP;
    protected int armor;
    protected int attack;
    protected List<Spell> effects;

    /**
     * Default constructor
     */
    public Entity(int currentHP, int maximumHP, int armor, int attack, List<Spell> effects) {
        this.currentHP = currentHP;
        this.maximumHP = maximumHP;
        this.armor = armor;
        this.attack = attack;
        this.effects = effects;
    }

    
    
    /**
     * Retourne les points de vie actuels de l'entité.
     *
     * @return points de vie actuels
     */
    public int getCurrentHP() {
        return currentHP;
    }

    
    /**
     * Modifie les points de vie actuels de l'entité.
     *
     * @param currentHP nouvelle valeur des points de vie
     */
    public void setCurrentHP(int currentHP) {
        this.currentHP = currentHP;
    }

    
    /**
     * Retourne le maximum des points de vie de l'entité.
     *
     * @return points de vie maximum
     */
    public int getMaximumHP() {
        return maximumHP;
    }

    
    /**
     * Définit le maximum des points de vie de l'entité.
     *
     * @param maximumHP nouvelle valeur du maximum des points de vie
     */
    public void setMaximumHP(int maximumHP) {
        this.maximumHP = maximumHP;
    }

    
    
    /**
     * Retourne la valeur d'armure de l'entité.
     *
     * @return valeur d'armure
     */
    public int getArmor() {
        return armor;
    }

    
    /**
     * Définit la valeur d'armure de l'entité.
     *
     * @param armor nouvelle valeur d'armure
     */
    public void setArmor(int armor) {
        this.armor = armor;
    }

    
    /**
     * Retourne la valeur d'attaque de l'entité.
     *
     * @return valeur d'attaque
     */
    public int getAttack() {
        return attack;
    }

    
    /**
     * Définit la valeur d'attaque de l'entité.
     *
     * @param attack nouvelle valeur d'attaque
     */
    public void setAttack(int attack) {
        this.attack = attack;
    }
 
    
    /**
     * Retourne la liste des effets (sorts) actuellement actifs sur l'entité.
     *
     * @return liste des effets actifs
     */
    public List<Spell> getEffects() {
        return effects;
    }

    
    /**
     * Ajoute un effet (sort) à la liste des effets actifs sur l'entité.
     *
     * @param effect effet à ajouter
     */
    public void addEffects(Spell effect) {
        effects.add(effect);
    }

    /**
     * L'entité attaque une autre entité, infligeant des dégâts calculés.
     *
     * @param other l'entité cible de l'attaque
     */
    public void attack(Entity other) {
    	int damage = Math.max(1, this.attack - other.armor);
        other.currentHP -= damage;
    }

    /**
     * Indique si l'entité est vivante (points de vie > 0).
     *
     * @return true si vivante, false sinon
     */
    public boolean isAlive() {
        return currentHP > 0;
    }

    /**
     * Indique si l'entité est morte (points de vie <= 0).
     *
     * @return true si morte, false sinon
     */
    public boolean isDead() {
        return currentHP <= 0;
    }

    
    /**
     * Applique tous les effets actifs sur l'entité et retire ceux qui sont expirés.
     */
    public void applyActiveEffects() {
    	Iterator<Spell> iterator = effects.iterator();
        while (iterator.hasNext()) {
            Spell effect = iterator.next();
            
            if (effect.getNbTurnLeft() > 0) {
                effect.apply(this);
            }

            if (effect.getNbTurnLeft() <= 0) {
                iterator.remove(); // Retirer les effets expirés
            }
        }
    }

}
