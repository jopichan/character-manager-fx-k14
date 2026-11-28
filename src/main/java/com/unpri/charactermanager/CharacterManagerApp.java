package com.unpri.charactermanager;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.CharacterController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * Titik masuk aplikasi Character Manager v0.7 (JavaFX + FXML).
 *
 * <p>Peran kelas ini hanya merangkai tiga lapisan MVC:
 * memuat View (FXML), membuat Model, lalu menyerahkan Model ke Controller
 * lewat {@code setManager()}. Tidak ada aturan bisnis di sini.</p>
 */
public class CharacterManagerApp extends Application {

    private static final String FXML_PATH = "view/CharacterView.fxml";

    @Override
    public void start(Stage stage) throws IOException {
        URL fxml = CharacterManagerApp.class.getResource(FXML_PATH);
        if (fxml == null) {
            throw new IllegalStateException(
                    "CharacterView.fxml tidak ditemukan di resources/com/unpri/charactermanager/view/. "
                    + "Pastikan branch feature/view sudah digabung ke main.");
        }

        FXMLLoader loader = new FXMLLoader(fxml);
        Parent root = loader.load();

        // Model dibuat satu kali, lalu disuntikkan ke Controller.
        CharacterController controller = loader.getController();
        controller.setManager(new CharacterManager());

        stage.setTitle("Character Manager v0.7");
        stage.setScene(new Scene(root, 960, 620));
        stage.setMinWidth(760);
        stage.setMinHeight(520);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}