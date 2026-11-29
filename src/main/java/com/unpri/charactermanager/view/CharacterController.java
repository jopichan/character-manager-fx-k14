package com.unpri.charactermanager.view;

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
 * perbarui tampilan). Aturan bisnis tetap di Model.</p>
 *
 * <p>Nama fx:id dan method mengikuti CONTRACT.md.</p>
 */
public class CharacterController {

    // Batas ini hanya untuk panah naik/turun Spinner (kenyamanan tampilan).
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

        showInfo("Siap. Isi form lalu tekan Simpan.");
    }

    /** Menerima Model dari CharacterManagerApp (dependency injection sederhana). */
    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {
        // Diisi pada commit berikutnya: baca input -> Model -> refreshList().
    }

    @FXML
    private void handleReset() {
        // Diisi pada commit berikutnya: kosongkan input dan pesan.
    }

    private void refreshList() {
        // Diisi pada commit berikutnya: bangun ulang kartu, countLabel, avgLevelLabel.
    }

    private void showInfo(String message) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: #2e7d32;");
    }
}