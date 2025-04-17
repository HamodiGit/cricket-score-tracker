//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 18-April-2025
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.List;
import java.util.Objects;

/**
 * Main JavaFX class for the Cricket Score Tracker application.
 * This class initializes the GUI using FXML, connects the controller, and supports
 * optional loading of a CSV data file if passed as a command-line argument.
 * It serves as the entry point when the program is launched via JavaFX.
 *
 * @author Muhammad Zohaib Talat
 * @version 1.0
 * @email muhammadzohaib.talat@ucalgary.ca
 */
public class JavaFXMain extends Application {

    /**
     * Called when the JavaFX application is launched.
     * Loads the GUI layout from FXML, connects the controller,
     * and optionally loads data from a provided CSV file.
     *
     * @param primaryStage The primary window (stage) for the application.
     * @throws Exception If loading the FXML layout fails.
     * @author Muhammad Zohaib Talat
     * @version 1.0
     * @email muhammadzohaib.talat@ucalgary.ca
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("main.fxml")));
        Parent root = loader.load();

        MainController controller = loader.getController();

        List<String> args = getParameters().getRaw(); // Retrieve command-line arguments

        if (!args.isEmpty()) {
            String filename = args.get(0);
            controller.loadFromStartupFile(filename); // Attempt to load CSV file at startup
        }

        primaryStage.setTitle("Cricket Score Tracker - GUI"); // Set application window title
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.setResizable(false);
        primaryStage.show(); // Display the JavaFX window
    }

    /**
     * Standard main method used when launching the application.
     * Delegates to the JavaFX launcher.
     *
     * @param args Optional CSV filename to load on startup.
     * @author Muhammad Zohaib Talat
     * @version 1.0
     * @email muhammadzohaib.talat@ucalgary.ca
     */
    public static void main(String[] args) {
        launch(args);
    }
}