package com.unpri.charactermanager.model;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class ModelCheck {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        Character c1 =
                new Character(
                        "Arthur",
                        CharacterType.WARRIOR,
                        10
                );

        manager.addCharacter(c1);

        System.out.println("Nama : " + c1.getName());
        System.out.println("Type : " + c1.getType());
        System.out.println("Level : " + c1.getLevel());

        System.out.println(
                "Total Character : "
                        + manager.getTotalCharacters()
        );

        System.out.println(
                "Arthur terdaftar : "
                        + manager.isNameTaken("Arthur")
        );

        manager.addCharacter(
                new Character(
                        "Robin",
                        CharacterType.ARCHER,
                        20
                )
        );

        System.out.println(
                "Average Level : "
                        + manager.getAverageLevel()
        );

        System.out.println(
                "Hit Points : "
                        + c1.getHitPoints()
        );

        System.out.println(
                "Attack Power : "
                        + c1.getAttackPower()
        );

        System.out.println(
                "Jumlah List : "
                        + manager.getAllCharacters().size()
        );
    }
}