
package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private ArrayList<Character> characters;

    public CharacterManager() {
        characters = new ArrayList<>();
    }

    // Menambahkan karakter baru
    public boolean addCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                    "Character tidak boleh null");
        }

        if (isNameTaken(character.getName())) {
            return false;
        }

        characters.add(character);
        return true;
    }

    // Mengambil seluruh karakter
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // Mengambil karakter berdasarkan role
    public ArrayList<Character> findByType(CharacterType type) {

        if (type == null) {
            return getAllCharacters();
        }

        ArrayList<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    // Menghapus karakter berdasarkan nama
    public boolean removeCharacter(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < characters.size(); i++) {

            if (characters.get(i).getName()
                    .equalsIgnoreCase(name.trim())) {

                characters.remove(i);
                return true;
            }
        }

        return false;
    }

    // Mengambil total karakter
    public int getTotalCharacters() {
        return characters.size();
    }

    // Memeriksa apakah nama sudah digunakan
    public boolean isNameTaken(String name) {

        if (name == null) {
            return false;
        }

        for (Character c : characters) {

            if (c.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // Menghitung rata-rata level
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
