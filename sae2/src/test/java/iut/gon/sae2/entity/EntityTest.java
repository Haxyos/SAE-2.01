package iut.gon.sae2.entity;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
class EntityTest {

    @Test
    void getCurrentHP() {
        // Arrange
        Entity entity = new Entity(100, 100, 10, 20, new ArrayList<>()) {
            @Override
            public void attack(Entity target) {
                // Implementation for the abstract method
            }
        };

        // Act
        int currentHP = entity.getCurrentHP();

        // Assert
        assertEquals(100, currentHP);
    }

    @Test
    void setCurrentHP() {
    }

    @Test
    void getMaximumHP() {
    }

    @Test
    void setMaximumHP() {
    }

    @Test
    void getArmor() {
    }

    @Test
    void setArmor() {
    }

    @Test
    void getAttack() {
    }

    @Test
    void setAttack() {
    }

    @Test
    void getEffects() {
    }

    @Test
    void addEffects() {
    }

    @Test
    void attack() {
    }

    @Test
    void isAlive() {
    }

    @Test
    void isDead() {
    }

    @Test
    void applyActiveEffects() {
    }
}