package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private ArrayList<Character> characters;

    public CharacterManager() {
        characters = new ArrayList<>();
    }

   public boolean addCharacter(Character character) {

    if (character == null) {
        throw new IllegalArgumentException("Character tidak boleh null");
    }

    if (isNameTaken(character.getName())) {
        return false;
    }

    characters.add(character);
    return true;
}
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public boolean isNameTaken(String name) {

        for (Character c : characters) {

            if (c.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }

    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character c : characters) {
            total += c.getLevel();
        }

        return (double) total / characters.size();
    }
}
