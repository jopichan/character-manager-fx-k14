package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * Controller untuk CharacterView.fxml.
 *
 * <p>Prinsip: Controller hanya mengatur ALUR (baca input, panggil Model,
 * perbarui tampilan). Aturan bisnis (nama tidak kosong, level 1-99)
 * tetap di Model; Controller hanya menampilkan pesannya.</p>
 *
 * <p>Nama fx:id dan method mengikuti CONTRACT.md.</p>
 */
public class CharacterController {

    // Batas ini hanya untuk panah naik/turun Spinner (kenyamanan tampilan).
    // Penentu akhir rentang level tetap konstruktor Character di Model.
    private static final int SPINNER_MIN = 1;
    private static final int SPINNER_MAX = 99;

    // ---- fx:id (identik dengan CONTRACT.md dan CharacterView.fxml) ----
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private VBox cardsBox;
    @FXML private Label countLabel;
    @FXML private Label avgLevelLabel;
    @FXML private Label statusLabel;

    private CharacterManager manager;

    /** Dipanggil otomatis oleh FXMLLoader setelah semua @FXML terisi. */
    @FXML
    private void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(SPINNER_MIN, SPINNER_MAX, SPINNER_MIN));
        levelSpinner.setEditable(true);

        // Teks yang diketik di spinner di-commit saat fokus berpindah.
        levelSpinner.getEditor().focusedProperty().addListener((obs, was, isNow) -> {
            if (!isNow) {
                commitLevelText();
            }
        });

        showInfo("Siap. Isi form lalu tekan Simpan.");
    }

    /** Menerima Model dari CharacterManagerApp (dependency injection sederhana). */
    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {
        if (manager == null) {
            showError("Model belum terpasang.");
            return;
        }

        Integer level = commitLevelText();
        if (level == null) {
            showError("Level harus berupa bilangan bulat.");
            levelSpinner.requestFocus();
            return;
        }

        String name = nameField.getText() == null ? "" : nameField.getText().trim();

        // 1. Tolak nama dobel.
        if (manager.isNameTaken(name)) {
            showError("Nama \"" + name + "\" sudah dipakai.");
            nameField.requestFocus();
            return;
        }

        try {
            // 2. Buat karakter. Aturan validasi ada di konstruktor Model.
            Character character = new Character(name, typeCombo.getValue(), level);

            // 3. Simpan.
            if (!manager.addCharacter(character)) {
                showError("Karakter \"" + name + "\" tidak dapat ditambahkan (duplikat).");
                return;
            }

            refreshList();
            resetForm();
            showInfo("Karakter \"" + name + "\" berhasil ditambahkan.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
            nameField.requestFocus();
        }
    }

    @FXML
    private void handleReset() {
        // Sesuai CONTRACT: kosongkan input DAN pesan.
        resetForm();
        messageLabel.setText("");
    }

    /** Membangun ulang kartu dan semua label ringkasan dari data Model. */
    private void refreshList() {
        cardsBox.getChildren().clear();
        if (manager == null) {
            return;
        }

        for (Character c : manager.getAllCharacters()) {
            cardsBox.getChildren().add(buildCard(c));
        }

        int total = manager.getTotalCharacters();
        String average = String.format("%.1f", manager.getAverageLevel());

        countLabel.setText("Jumlah karakter: " + total);
        avgLevelLabel.setText("Rata-rata level: " + average);
        statusLabel.setText(total + " karakter terdaftar | rata-rata level " + average);
    }

    private VBox buildCard(Character c) {
        Label name = new Label(c.getName());
        name.getStyleClass().add("card-name");
        name.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

        Label type = new Label(String.valueOf(c.getType()));
        type.getStyleClass().add("card-type");

        Label stats = new Label("Level " + c.getLevel()
                + "  |  HP " + c.getHitPoints()
                + "  |  ATK " + c.getAttackPower());
        stats.getStyleClass().add("card-stats");

        VBox card = new VBox(4, name, type, stats);
        card.getStyleClass().addAll("card", "type-" + String.valueOf(c.getType()).toLowerCase());
        card.setStyle("-fx-padding: 12; -fx-background-radius: 10; "
                + "-fx-border-radius: 10; -fx-border-color: #bdbdbd; -fx-background-color: #fafafa;");
        return card;
    }

    private void resetForm() {
        nameField.clear();
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(SPINNER_MIN);
        nameField.requestFocus();
    }

    /**
     * Membaca teks spinner dan menyimpannya ke value factory.
     * Rentang level sengaja TIDAK diperiksa di sini: itu aturan bisnis milik Model.
     *
     * @return angka level yang diketik, atau null bila teks bukan bilangan bulat
     */
    private Integer commitLevelText() {
        try {
            int value = Integer.parseInt(levelSpinner.getEditor().getText().trim());
            levelSpinner.getValueFactory().setValue(value);
            return value;
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void showInfo(String message) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: #2e7d32;");
    }

    private void showError(String message) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: #c62828;");
    }
}