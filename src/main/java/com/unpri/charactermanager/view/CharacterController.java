
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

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
    private Label nameCounter;

    @FXML
    private Label listHeaderLabel;

    @FXML
    private VBox cardsBox;

    @FXML
    private Label countLabel;

    @FXML
    private Label avgLevelLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Button saveButton;

    @FXML
    private Button deleteButton;

    @FXML
    private ComboBox<CharacterType> filterCombo;

    private CharacterManager manager;

    private Character selectedCharacter;

    private VBox selectedCard;

    private static final String CARD_NORMAL =
            "-fx-background-color:#232A34;"
            + "-fx-padding:12;"
            + "-fx-background-radius:8;"
            + "-fx-border-color:#3A4454;"
            + "-fx-border-radius:8;";

    private static final String CARD_HOVER =
            "-fx-background-color:#303B4B;"
            + "-fx-padding:12;"
            + "-fx-background-radius:8;"
            + "-fx-border-color:#E9B85B;"
            + "-fx-border-radius:8;";

    private static final String CARD_SELECTED =
            "-fx-background-color:#45402F;"
            + "-fx-padding:12;"
            + "-fx-background-radius:8;"
            + "-fx-border-color:#E9B85B;"
            + "-fx-border-width:2;"
            + "-fx-border-radius:8;";

    @FXML
    private void initialize() {

        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        filterCombo.getItems().setAll(CharacterType.values());
        filterCombo.getItems().add(0, null);
        filterCombo.setPromptText("Semua Role");
        filterCombo.getSelectionModel().selectFirst();

        // ChangeListener untuk penghitung nama
        ChangeListener<String> nameListener =
                (observable, oldValue, newValue) -> {

                    int length = newValue.length();

                    nameCounter.setText(length + "/20");

                    saveButton.setDisable(
                            newValue.trim().isEmpty()
                    );

                    if (!messageLabel.getText().isEmpty()) {
                        messageLabel.setText("");
                    }
                };

        nameField.textProperty().addListener(nameListener);

        deleteButton.setDisable(true);

        nameField.setOnKeyPressed(this::handleNameKey);
    }

    public void setManager(CharacterManager manager) {

        this.manager = manager;

        refreshList();
    }

    // Menyimpan karakter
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

        if (name.length() < 3 || name.length() > 20) {
            showError("Nama harus 3-20 karakter");
            return;
        }

        if (!name.matches("[a-zA-Z ]+")) {
            showError("Nama hanya huruf dan spasi");
            return;
        }

        if (manager.isNameTaken(name)) {
            showError("Nama sudah dipakai");
            return;
        }

        try {

            int level = Integer.parseInt(
                    levelField.getText().trim()
            );

            Character character = new Character(
                    name,
                    typeCombo.getValue(),
                    level
            );

            boolean success = manager.addCharacter(character);

            if (!success) {
                showError("Nama sudah dipakai");
                return;
            }

            resetForm();
            refreshList();

            showInfo("Tersimpan: " + name);

        } catch (NumberFormatException e) {

            showError("Level harus berupa angka");
            levelField.requestFocus();

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());
        }
    }

    // Reset form
    @FXML
    private void handleReset() {

        resetForm();

        messageLabel.setText("");
        statusLabel.setText("Form berhasil direset");
    }

    private void resetForm() {

        nameField.clear();
        levelField.clear();

        typeCombo.getSelectionModel().selectFirst();

        nameField.requestFocus();

        updateSelection(null, null);
    }

    // Event keyboard ESC dan Ctrl + Enter
    @FXML
    private void handleNameKey(KeyEvent event) {

        // ESC untuk membersihkan form
        if (event.getCode() == KeyCode.ESCAPE) {

            resetForm();

            messageLabel.setText("");
            statusLabel.setText(
                    "Form dibersihkan dengan tombol ESC"
            );

            event.consume();
        }

        // Ctrl + Enter untuk menyimpan karakter
        else if (event.getCode() == KeyCode.ENTER
                && event.isControlDown()) {

            handleSave();

            event.consume();
        }
    }

    // Filter role
    @FXML
    private void handleFilter() {

        if (manager == null || filterCombo == null) {
            return;
        }

        CharacterType selectedType = filterCombo.getValue();

        refreshList(selectedType);
    }

    // Menampilkan kartu berdasarkan filter
    private void refreshList() {

        refreshList(
                filterCombo == null ? null : filterCombo.getValue()
        );
    }

    private void refreshList(CharacterType filterType) {

        if (manager == null) {
            return;
        }

        cardsBox.getChildren().clear();

        ArrayList<Character> displayedCharacters;

        if (filterType == null) {
            displayedCharacters = manager.getAllCharacters();
        } else {
            displayedCharacters = manager.findByType(filterType);
        }

        if (selectedCharacter != null
                && !manager.getAllCharacters().contains(selectedCharacter)) {
            updateSelection(null, null);
        }

        for (Character character : displayedCharacters) {

            VBox card = createCard(character);

            cardsBox.getChildren().add(card);
        }

        listHeaderLabel.setText(
                displayedCharacters.size()
                        + " dari "
                        + manager.getTotalCharacters()
                        + " karakter"
        );

        countLabel.setText(
                String.valueOf(manager.getTotalCharacters())
        );

        avgLevelLabel.setText(
                String.format("%.1f", manager.getAverageLevel())
        );

        statusLabel.setText(
                manager.getTotalCharacters() + " karakter terdaftar"
        );
    }

    // Membuat kartu karakter
    private VBox createCard(Character character) {

        VBox card = new VBox(5);

        card.setStyle(CARD_NORMAL);

        Label name = new Label(character.getName());

        Label type = new Label(
                "Role: " + character.getType()
        );

        Label level = new Label(
                "Level: " + character.getLevel()
        );

        name.setStyle(
                "-fx-text-fill:white;"
                + "-fx-font-weight:bold;"
                + "-fx-font-size:14px;"
        );

        type.setStyle("-fx-text-fill:#DDDDDD;");
        level.setStyle("-fx-text-fill:#DDDDDD;");

        card.getChildren().addAll(name, type, level);

        // Event mouse masuk
        card.setOnMouseEntered(event -> {

            if (card != selectedCard) {
                card.setStyle(CARD_HOVER);
            }
        });

        // Event mouse keluar
        card.setOnMouseExited(event -> {

            if (card != selectedCard) {
                card.setStyle(CARD_NORMAL);
            }
        });

        // Event klik dan klik ganda
        card.setOnMouseClicked(event -> {

            if (event.getButton() != MouseButton.PRIMARY) {
                return;
            }

            if (event.getClickCount() == 1) {

                selectCard(card, character);

            } else if (event.getClickCount() == 2) {

                nameField.setText(character.getName());
                nameField.requestFocus();

                nameField.positionCaret(
                        nameField.getText().length()
                );

                statusLabel.setText(
                        "Nama " + character.getName()
                                + " disalin ke form"
                );
            }
        });

        if (character == selectedCharacter) {
            card.setStyle(CARD_SELECTED);
            selectedCard = card;
        }

        return card;
    }

    // Memilih atau membatalkan pilihan kartu
    private void selectCard(VBox card, Character character) {

        if (selectedCharacter == character) {

            updateSelection(null, null);

            statusLabel.setText(
                    "Pilihan karakter dibatalkan"
            );

        } else {

            updateSelection(card, character);

            statusLabel.setText(
                    "Karakter dipilih: " + character.getName()
            );
        }
    }

    // Memperbarui pilihan kartu
    private void updateSelection(
            VBox card,
            Character character) {

        if (selectedCard != null) {
            selectedCard.setStyle(CARD_NORMAL);
        }

        selectedCard = card;
        selectedCharacter = character;

        if (selectedCard != null) {
            selectedCard.setStyle(CARD_SELECTED);
        }

        deleteButton.setDisable(selectedCharacter == null);
    }

    // Menghapus karakter terpilih
    @FXML
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            return;
        }

        String name = selectedCharacter.getName();

        boolean deleted = manager.removeCharacter(name);

        if (deleted) {

            updateSelection(null, null);

            refreshList();

            showInfo(
                    "Karakter " + name + " berhasil dihapus"
            );

        } else {

            showError("Karakter gagal dihapus");
        }
    }

    private void showInfo(String message) {

        messageLabel.setText(message);

        messageLabel.setStyle(
                "-fx-text-fill:#2e7d32;"
        );
    }

    private void showError(String message) {

        messageLabel.setText(message);

        messageLabel.setStyle(
                "-fx-text-fill:#c62828;"
        );
    }
}
