package reg.com;

import java.io.IOException;
import java.util.regex.Pattern;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Controller for the registration form (primary view).
 *
 * <p>Validates each field using regular expressions when the user moves
 * focus away from that field. The "Add" button is only enabled when every
 * field contains valid data.</p>
 *
 * <p>Validation rules:
 * <ul>
 *   <li>First / Last Name – 2–25 alphabetic characters</li>
 *   <li>Email – must be a Farmingdale address ({@code @farmingdale.edu})</li>
 *   <li>Date of Birth – MM/DD/YYYY format</li>
 *   <li>Zip Code – exactly 5 digits</li>
 * </ul>
 * </p>
 *
 * @author Victor
 * @version 1.0
 * @see SecondaryController
 */
public class PrimaryController {

    // ── Regex patterns ──────────────────────────────────────────────────────

    /** Matches 2–25 alphabetic characters (allows hyphens for compound names). */
    private static final Pattern NAME_PATTERN =
            Pattern.compile("[A-Za-z\\-]{2,25}");

    /** Matches a Farmingdale College email address. */
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("[a-zA-Z0-9._%+\\-]+@farmingdale\\.edu");

    /** Matches a date in MM/DD/YYYY format with basic range checks. */
    private static final Pattern DOB_PATTERN =
            Pattern.compile("(0[1-9]|1[0-2])/(0[1-9]|[12]\\d|3[01])/(19|20)\\d{2}");

    /** Matches exactly 5 digits. */
    private static final Pattern ZIP_PATTERN =
            Pattern.compile("\\d{5}");

    // ── FXML-injected controls ───────────────────────────────────────────────

    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField emailField;
    @FXML private TextField dobField;
    @FXML private TextField zipField;

    @FXML private Label firstNameStatus;
    @FXML private Label lastNameStatus;
    @FXML private Label emailStatus;
    @FXML private Label dobStatus;
    @FXML private Label zipStatus;

    @FXML private Button addButton;

    // Tracks whether each field is currently valid
    private boolean firstNameValid = false;
    private boolean lastNameValid  = false;
    private boolean emailValid     = false;
    private boolean dobValid       = false;
    private boolean zipValid       = false;

    // ── Initialization ───────────────────────────────────────────────────────

    /**
     * Called automatically by JavaFX after FXML injection.
     * Attaches focus-lost listeners to each field so validation runs
     * when the user tabs or clicks away.
     */
    @FXML
    public void initialize() {
        attachFocusListener(firstNameField, firstNameStatus, NAME_PATTERN,
                "Valid name", "2–25 letters required",
                valid -> { firstNameValid = valid; refreshAddButton(); });

        attachFocusListener(lastNameField, lastNameStatus, NAME_PATTERN,
                "Valid name", "2–25 letters required",
                valid -> { lastNameValid = valid; refreshAddButton(); });

        attachFocusListener(emailField, emailStatus, EMAIL_PATTERN,
                "Valid Farmingdale email", "Must end with @farmingdale.edu",
                valid -> { emailValid = valid; refreshAddButton(); });

        attachFocusListener(dobField, dobStatus, DOB_PATTERN,
                "Valid date", "Use MM/DD/YYYY format",
                valid -> { dobValid = valid; refreshAddButton(); });

        attachFocusListener(zipField, zipStatus, ZIP_PATTERN,
                "Valid zip code", "Must be exactly 5 digits",
                valid -> { zipValid = valid; refreshAddButton(); });
    }

    // ── Event handlers ───────────────────────────────────────────────────────

    /**
     * Handles the "Add" button click. Stores the validated form data and
     * navigates to the confirmation screen.
     *
     * @throws IOException if the secondary FXML cannot be loaded
     */
    @FXML
    private void handleAdd() throws IOException {
        App.setSubmittedData(
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                emailField.getText().trim(),
                dobField.getText().trim(),
                zipField.getText().trim()
        );
        App.setRoot("secondary");
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    /**
     * Attaches a focus-lost listener to {@code field} that validates its text
     * against {@code pattern} and updates {@code statusLabel} accordingly.
     *
     * @param field       the TextField to monitor
     * @param statusLabel the Label that displays the validation result
     * @param pattern     the compiled regex Pattern to test against
     * @param okMsg       message shown when input is valid
     * @param errMsg      message shown when input is invalid
     * @param callback    receives {@code true} if valid, {@code false} otherwise
     */
    private void attachFocusListener(TextField field, Label statusLabel,
                                     Pattern pattern, String okMsg, String errMsg,
                                     java.util.function.Consumer<Boolean> callback) {
        field.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            // Validate only when focus leaves the field
            if (!isNowFocused) {
                String text = field.getText().trim();
                boolean valid = !text.isEmpty() && pattern.matcher(text).matches();
                updateStatus(statusLabel, valid, okMsg, errMsg);
                callback.accept(valid);
            }
        });
    }

    /**
     * Updates a status label with a coloured validity message.
     *
     * @param label  the Label to update
     * @param valid  {@code true} if the field value passed validation
     * @param okMsg  text to display on success (shown in green)
     * @param errMsg text to display on failure (shown in red)
     */
    private void updateStatus(Label label, boolean valid, String okMsg, String errMsg) {
        if (valid) {
            label.setText("✔ " + okMsg);
            label.setStyle("-fx-text-fill: #27ae60; -fx-font-size: 12px;");
        } else {
            label.setText("✘ " + errMsg);
            label.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 12px;");
        }
    }

    /** Enables the Add button only when every field is valid. */
    private void refreshAddButton() {
        boolean allValid = firstNameValid && lastNameValid
                && emailValid && dobValid && zipValid;
        addButton.setDisable(!allValid);

        // Update button style to reflect enabled/disabled state
        if (allValid) {
            addButton.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; " +
                    "-fx-font-size: 14px; -fx-font-weight: bold; " +
                    "-fx-padding: 10 30; -fx-background-radius: 5; -fx-cursor: hand;");
        } else {
            addButton.setStyle("-fx-background-color: #bdc3c7; -fx-text-fill: #7f8c8d; " +
                    "-fx-font-size: 14px; -fx-font-weight: bold; " +
                    "-fx-padding: 10 30; -fx-background-radius: 5;");
        }
    }
}
