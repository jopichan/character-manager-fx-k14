package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeCombo;

   @FXML
    private TextField levelField;

    @FXML
    private Label messageLabel;

    @FXML
    private VBox cardsBox;

    @FXML
    private Label countLabel;

    @FXML
    private Label avgLevelLabel;

    @FXML
    private Label statusLabel;

    private CharacterManager manager;

 @FXML
private void initialize() {

    System.out.println("Initialize jalan");

    System.out.println(CharacterType.values().length);

    typeCombo.getItems().addAll(
            CharacterType.values());

    System.out.println(
            typeCombo.getItems().size());

    typeCombo.getSelectionModel()
            .selectFirst();
}

    public void setManager(CharacterManager manager) {

        this.manager = manager;

        refreshList();
    }

    @FXML
    private void handleSave() {

        if (manager == null) {
            return;
        }

        String name = nameField.getText().trim();

        if (name.isEmpty()) {

            showError("Nama wajib diisi");

            return;
        }

        if (name.length() < 3 ||
                name.length() > 20) {

            showError(
                    "Nama harus 3-20 karakter");

            return;
        }

        if (!name.matches("[a-zA-Z ]+")) {

            showError(
                    "Nama hanya huruf dan spasi");

            return;
        }

        if (manager.isNameTaken(name)) {

            showError(
                    "Nama sudah dipakai");

            return;
        }

        try {

            int level;

try {

    level = Integer.parseInt(
            levelField.getText().trim());

} catch (NumberFormatException e) {

    showError(
            "Level harus berupa angka");

    levelField.requestFocus();

    return;
}

            Character character =
                    new Character(
                            name,
                            typeCombo.getValue(),
                            level);

            boolean success =
                    manager.addCharacter(
                            character);

            if (!success) {

                showError(
                        "Nama sudah dipakai");

                return;
            }

            refreshList();

            resetForm();

            showInfo(
                    "Tersimpan: " + name);

        } catch (Exception e) {

            showError(
                    e.getMessage());
        }
    }

    @FXML
    private void handleReset() {

        resetForm();

        messageLabel.setText("");

        statusLabel.setText(
                "Form berhasil direset");
    }

    private void resetForm() {

    nameField.clear();

    typeCombo.getSelectionModel()
            .selectFirst();

    levelField.clear();
}


    private void refreshList() {

        cardsBox.getChildren().clear();

        for (Character c :
                manager.getAllCharacters()) {

            VBox card = new VBox(5);

            card.setStyle(
                    "-fx-background-color:#232A34;"
                            + "-fx-padding:12;"
                            + "-fx-background-radius:8;"
                            + "-fx-border-color:#3A4454;"
                            + "-fx-border-radius:8;"
            );

            Label name =
                    new Label(
                            c.getName());

            Label type =
                    new Label(
                            "Role: "
                                    + c.getType());

            Label level =
                    new Label(
                            "Level: "
                                    + c.getLevel());

            name.setStyle(
                    "-fx-text-fill:white;"
                            + "-fx-font-weight:bold;"
                            + "-fx-font-size:14px;"
            );

            type.setStyle(
                    "-fx-text-fill:#DDDDDD;"
            );

            level.setStyle(
                    "-fx-text-fill:#DDDDDD;"
            );

            card.getChildren().addAll(
                    name,
                    type,
                    level);

            cardsBox.getChildren().add(
                    card);
        }

        countLabel.setText(
                String.valueOf(
                        manager.getTotalCharacters()));

        avgLevelLabel.setText(
                String.format(
                        "%.1f",
                        manager.getAverageLevel()));

        statusLabel.setText(
                manager.getTotalCharacters()
                        + " karakter terdaftar");
    }

    private void showInfo(
            String message) {

        messageLabel.setText(
                message);

        messageLabel.setStyle(
                "-fx-text-fill:#2e7d32;");
    }

    private void showError(
            String message) {

        messageLabel.setText(
                message);

        messageLabel.setStyle(
                "-fx-text-fill:#c62828;");
    }
}