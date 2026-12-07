package com.unpri.charactermanager.model;

public class Character {

    private String name;
    private CharacterType type;
    private int level;

    public Character(String name, CharacterType type, int level) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama tidak boleh kosong");
        }

        if (type == null) {
            throw new IllegalArgumentException(
                    "Type tidak boleh null");
        }

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus antara 1-99");
        }

        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {

        switch (type) {
            case WARRIOR:
                return 100 + (level * 10);

            case MAGE:
                return 70 + (level * 6);

            case ARCHER:
                return 80 + (level * 7);

            case HEALER:
                return 90 + (level * 5);

            default:
                return 0;
        }
    }

    public int getAttackPower() {

        switch (type) {
            case WARRIOR:
                return 20 + (level * 2);

            case MAGE:
                return 25 + (level * 3);

            case ARCHER:
                return 22 + (level * 2);

            case HEALER:
                return 15 + level;

            default:
                return 0;
        }
    }

    @Override
    public String toString() {
        return name + " (" + type + ") Lv." + level;
    }
}