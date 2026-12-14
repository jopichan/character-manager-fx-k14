package com.unpri.charactermanager;

import java.io.IOException;
import java.net.URL;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.CharacterController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    private static final String FXML_PATH =
            "/com/unpri/charactermanager/view/CharacterView.fxml";

    @Override
    public void start(Stage stage) throws IOException {

        URL fxml =
                CharacterManagerApp.class.getResource(FXML_PATH);

        if (fxml == null) {

            throw new IllegalStateException(
                    "CharacterView.fxml tidak ditemukan");
        }

        FXMLLoader loader =
                new FXMLLoader(fxml);

        Parent root =
                loader.load();

        CharacterController controller =
                loader.getController();

        CharacterManager manager =
                new CharacterManager();

        manager.addCharacter(
                new Character(
                        "Arjuna",
                        CharacterType.WARRIOR,
                        5));

        manager.addCharacter(
                new Character(
                        "Merlin",
                        CharacterType.MAGE,
                        3));

        manager.addCharacter(
                new Character(
                        "Athena",
                        CharacterType.ARCHER,
                        4));

        controller.setManager(manager);

        Scene scene = new Scene(root);

        stage.setTitle(
                "Character Manager v0.7");

        stage.setScene(scene);

        stage.setMinWidth(900);

        stage.setMinHeight(650);

        stage.show();
    }

    public static void main(String[] args) {

        launch(args);
    }
}