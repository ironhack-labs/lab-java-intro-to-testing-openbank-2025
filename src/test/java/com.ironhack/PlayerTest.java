package com.ironhack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class PlayerTest {

    class TestPlayer extends Player {
        public TestPlayer(int health, int strength, int live) { super(health, strength, live); }
    }





    @Test
    public void  testAttackAndCheckHealth() {
        Player p1 = new TestPlayer(10, 5, 3);

        Player p2 = new TestPlayer(10, 2, 3);

        p1.attack(p2);
        assertEquals(5, p2.getHealth());

        p1.attack(p2);
        assertEquals(2, p2.getLives()); // Lives 3 -> 2
        assertEquals(10, p2.getHealth()); // Health restored to 10
    }
}