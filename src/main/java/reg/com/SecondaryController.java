package reg.com;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controller for the confirmation screen (secondary view).
 *
 * <p>Reads the submitted form data stored in {@link App} and displays it
 * so the user can review what was registered. A "Register Another User"
 * button navigates back to the registration form.</p>
 *
 * @author Victor
 * @version 1.0
 * @see PrimaryController
 * @see App#getSubmittedData()
 */
public class SecondaryController {

    @FXML private Label firstNameLabel;
    @FXML private Label lastNameLabel;
    @FXML private Label emailLabel;
    @FXML private Label dobLabel;
    @FXML private Label zipLabel;

    /**
     * Called automatically by JavaFX after FXML injection.
     * Populates the confirmation labels with data from {@link App#getSubmittedData()}.
     */
    @FXML
    public void initialize() {
        String[] data = App.getSubmittedData();
        if (data != null) {
            firstNameLabel.setText(data[0]);
            lastNameLabel.setText(data[1]);
            emailLabel.setText(data[2]);
            dobLabel.setText(data[3]);
            zipLabel.setText(data[4]);
        }
    }

    /**
     * Navigates back to the registration form, clearing the previous session.
     *
     * @throws IOException if the primary FXML cannot be loaded
     */
    @FXML
    private void handleBack() throws IOException {
        App.setRoot("primary");
    }
}
