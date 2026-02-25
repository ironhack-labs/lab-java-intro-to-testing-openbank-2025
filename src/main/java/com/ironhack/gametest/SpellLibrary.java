package com.ironhack.gametest;

/**
 * Interface for providing random spells (dependency injection friendly)
 */
public interface SpellLibrary {
    String getRandomSpell();
}