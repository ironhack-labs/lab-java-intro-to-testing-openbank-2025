package com.ironhack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WarriorTest {
    private Warrior warrior;

    @BeforeEach
    void setUp(){
        warrior = new Warrior(100, 35, 10, 5);

    }

    @Test
    void testDecrementLivePoints() {
        //take damage to decrease health  then decrement lives and check if health is reset to 100
        warrior.setHealth(29);
        warrior.decremenetLives();
        assertEquals(9, warrior.getLives());
        assertEquals(100, warrior.getHealth());
    }

    @Test
    void decrementLive_printMessage_underZeroLives() {
        warrior.setHealth(29);
        warrior.setLives(1);

        warrior.decremenetLives();
        assertEquals(0, warrior.getLives());
        assertEquals(29, warrior.getHealth());
    }

    @Test
    void convertToElf() {
        Elf elf = warrior.convertToElf();
        assertEquals(warrior.getHealth(), elf.getHealth());
        assertEquals(warrior.getStrength(), elf.getStrength());
        assertEquals(warrior.getLives(), elf.getLives());
        assertEquals(10, elf.getSpeed());
    }

    @Test
    void attackToPlayer() {
        Player player = new Player(100, 50, 10) {
        };
        warrior.attack(player);
        assertEquals(65, player.getHealth());
    }

    @Test
    void checkHealth_decrementLives_underZeroHealth() {
        // Set health to 0 and check if lives are decremented and health is reset to 100
        warrior.setHealth(0);
        warrior.checkHealth();
        assertEquals(9, warrior.getLives());

        assertEquals(100, warrior.getHealth());

    }

    @Test
    void checkHealth_doNotDecrementLives_aboveZeroHealth() {
        // Set health to a positive value and check that lives are not decremented
        warrior.setHealth(50);
        warrior.checkHealth();
        assertEquals(10, warrior.getLives());
        assertEquals(50, warrior.getHealth());
    }





}