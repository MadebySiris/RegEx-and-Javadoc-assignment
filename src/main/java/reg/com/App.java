package reg.com;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Entry point for the JavaFX Registration Form application.
 *
 * <p>Manages scene switching between the registration form (primary view)
 * and the confirmation screen (secondary view). Also provides a static
 * data holder so form values can be passed between controllers.</p>
 *
 * @author Siris St.Victor
 * @version 1.0
 */
public class App extends Application {

    private static Scene scene;

    // Holds submitted form data so SecondaryController can display it
    private static String[] submittedData = new String[5];

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 700, 420);
        stage.setTitle("User Registration");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Switches the current scene root to the given FXML view.
     *
     * @param fxml the name of the FXML file (without extension) to load
     * @throws IOException if the FXML file cannot be found or loaded
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Stores the validated form data before navigating to the secondary view.
     *
     * @param firstName the validated first name
     * @param lastName  the validated last name
     * @param email     the validated email address
     * @param dob       the validated date of birth in MM/DD/YYYY format
     * @param zip       the validated 5-digit zip code
     */
    static void setSubmittedData(String firstName, String lastName,
                                  String email, String dob, String zip) {
        submittedData[0] = firstName;
        submittedData[1] = lastName;
        submittedData[2] = email;
        submittedData[3] = dob;
        submittedData[4] = zip;
    }

    /**
     * Returns the most recently submitted form data.
     *
     * @return a String array of length 5: [firstName, lastName, email, dob, zip]
     */
    static String[] getSubmittedData() {
        return submittedData;
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
