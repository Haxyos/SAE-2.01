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

    public int getCurrentHP() {
        return currentHP;
    }

    public void setCurrentHP(int currentHP) {
        this.currentHP = currentHP;
    }

    public int getMaximumHP() {
        return maximumHP;
    }

    public void setMaximumHP(int maximumHP) {
        this.maximumHP = maximumHP;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public List<Spell> getEffects() {
        return effects;
    }

    public void addEffects(Spell effect) {
        effects.add(effect);
    }

    /**
     * @param other
     */
    public void attack(Entity other) {
        other.currentHP -= this.attack - other.armor;
    }

    /**
     * @return
     */
    public boolean isAlive() {
        return currentHP > 0;
    }

    /**
     * @return
     */
    public boolean isDead() {
        return currentHP <= 0;
    }

    public void applyActiveEffects() {
        for (Spell effect : effects) {
            if(effect.isSpecificEffect()) {
                effect.specificEffect(this);
            }
            effect.apply(this);
        }
    }

}
