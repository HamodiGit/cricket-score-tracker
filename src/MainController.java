//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 18-April-2025
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import java.io.File;
import javafx.stage.FileChooser;
import java.util.HashMap;
import java.util.Map;

/**
 * Controller class for the JavaFX Cricket Score Tracker GUI.
 * Handles all user interactions with the interface including team/player creation,
 * stat updates, deletions, and output operations. Works in coordination with the
 * FXML layout file and responds to button and menu events via @FXML methods.
 * It acts as a bridge between the GUI components and the backend logic in Data.java.
 *
 * @author Muhammad Ahmad
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca
 */
public class MainController {

    // === Input Fields ===
    /** Text field for entering a team name (used in adding/updating/removing a team). */
    @FXML private TextField teamNameField;
    /** Text field for entering number of matches won by a team. */
    @FXML private TextField teamWinsField;
    /** Text field for entering a player's name. */
    @FXML private TextField playerNameField;
    /** Text field for entering a player's jersey number. */
    @FXML private TextField jerseyField;
    /** Text field for entering number of matches played by the player. */
    @FXML private TextField matchesField;
    /** Text field for entering number of runs scored by the player. */
    @FXML private TextField runsField;
    /** Text field for entering number of wickets taken by the player. */
    @FXML private TextField wicketsField;
    /** Text field for entering number of catches taken by the player. */
    @FXML private TextField catchesField;
    /** Dropdown menu for selecting a player's role (Batsman, Bowler, etc.). */
    @FXML private ComboBox<String> playerRoleDropdown;

    // === Output Fields ===
    /** Text field for entering the team name to query in the output menu. */
    @FXML private TextField outputTeamNameField;
    /** Text field for entering the player name to query in the output menu. */
    @FXML private TextField outputPlayerNameField;

    // === ToggleGroups ===
    /** Toggle group to manage mutually exclusive input radio button selections. */
    @FXML private ToggleGroup inputToggle;
    /** Toggle group to manage mutually exclusive output radio button selections. */
    @FXML private ToggleGroup outputToggle;

    // === Input Radio Buttons ===
    /** Radio button to select "Add Team" operation. */
    @FXML private RadioButton addTeamRadio;
    /** Radio button to select "Update Team" operation. */
    @FXML private RadioButton updateTeamRadio;
    /** Radio button to select "Remove Team" operation. */
    @FXML private RadioButton removeTeamRadio;
    /** Radio button to select "Add Player" operation. */
    @FXML private RadioButton addPlayerRadio;
    /** Radio button to select "Update Player" operation. */
    @FXML private RadioButton updatePlayerRadio;
    /** Radio button to select "Delete Player" operation. */
    @FXML private RadioButton deletePlayerRadio;

    // === Output Radio Buttons ===
    /** Radio button to display all teams and players. */
    @FXML private RadioButton overallDataRadio;
    /** Radio button to display top 3 batsmen by runs. */
    @FXML private RadioButton topBatsmanRadio;
    /** Radio button to display top 3 bowlers by wickets. */
    @FXML private RadioButton topBowlerRadio;
    /** Radio button to display dream team selection. */
    @FXML private RadioButton dreamTeamRadio;
    /** Radio button to display total runs by a specific player. */
    @FXML private RadioButton totalRunsRadio;
    /** Radio button to display total wickets by a specific player. */
    @FXML private RadioButton totalWicketsRadio;
    /** Radio button to display total matches played by a specific player. */
    @FXML private RadioButton totalMatchesRadio;
    /** Radio button to display total catches by a specific player. */
    @FXML private RadioButton totalCatchesRadio;
    /** Radio button to display total team wins. */
    @FXML private RadioButton totalWinsRadio;

    // === Buttons ===
    /** Button to confirm input operations (add, update, delete). */
    @FXML private Button enterButton;
    /** Button to confirm output display requests. */
    @FXML private Button printButton;

    // === Output Console ===
    /** Scrollable console box to display system messages and query results. */
    @FXML private TextFlow consoleOutput;

    // === Data Manager ===
    /** Backend data model that stores teams, players, and performs operations. */
    private final Data data = new Data();


    // === Initialization ===

    /**
     * Automatically called after the FXML file is loaded.
     * Sets up the GUI state by disabling all inputs, linking event handlers,
     * and preparing dropdown values and output field states.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @FXML
    public void initialize() {
        disableAllInputs();             // Disable all input fields initially
        setupRadioButtonHandlers();     // Configure input menu radio button behavior
        setupValidationListeners();     // Enable enter button only when inputs are valid
        setupOutputMenuHandlers();      // Configure output menu radio button behavior

        // Populate role dropdown with all valid Role options
        playerRoleDropdown.getItems().addAll("Batsman", "Bowler", "AllRounder", "Wicketkeeper");

        // Initially disable output fields and print button until a valid option is selected
        outputTeamNameField.setDisable(true);
        outputPlayerNameField.setDisable(true);
        printButton.setDisable(true);
    }

    /**
     * Loads player and team data from a CSV file at application startup.
     * This method is triggered by the JavaFXMain class when a filename
     * is passed as a command-line argument. It appends the result to
     * the on-screen console.
     *
     * @param filename The name of the CSV file to load.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void loadFromStartupFile(String filename) {
        // Call the backend method to load data and store the result message
        String result = data.loadFromCSV(filename);

        // Display confirmation message in the GUI console
        appendToConsole("Loaded from startup file: " + result);
    }

    // === Input Validation Logic ===

    /**
     * Disables all input fields and the Enter button.
     * This method is called during initialization and whenever
     * no valid input action is selected, to prevent unintended input.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private void disableAllInputs() {
        teamNameField.setDisable(true);         // Disable team name field
        teamWinsField.setDisable(true);         // Disable team wins field
        playerNameField.setDisable(true);       // Disable player name field
        playerRoleDropdown.setDisable(true);    // Disable player role selection
        jerseyField.setDisable(true);           // Disable jersey number field
        matchesField.setDisable(true);          // Disable matches played field
        runsField.setDisable(true);             // Disable runs scored field
        wicketsField.setDisable(true);          // Disable wickets taken field
        catchesField.setDisable(true);          // Disable catches field
        enterButton.setDisable(true);           // Disable Enter button until valid state
    }

    /**
     * Sets up listeners for the input radio buttons in the GUI.
     * Based on the selected radio button, this method enables or disables
     * the appropriate input fields and ensures all other inputs are reset.
     * This allows only the fields relevant to the selected action
     * (e.g., add team, update player) to be interactable.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private void setupRadioButtonHandlers() {
        inputToggle.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            disableAllInputs(); // Reset all fields before enabling the relevant ones

            // === Enable fields for "Add Team" or "Update Team" ===
            if (newToggle == addTeamRadio || newToggle == updateTeamRadio) {
                teamNameField.setDisable(false);
                teamWinsField.setDisable(false);
            }

            // === Enable fields for "Remove Team" ===
            else if (newToggle == removeTeamRadio) {
                teamNameField.setDisable(false);
            }

            // === Enable fields for "Add Player" ===
            else if (newToggle == addPlayerRadio) {
                teamNameField.setDisable(false);
                playerNameField.setDisable(false);
                playerRoleDropdown.setDisable(false);
                jerseyField.setDisable(false);
                matchesField.setDisable(false);
                runsField.setDisable(false);
                wicketsField.setDisable(false);
                catchesField.setDisable(false);
            }

            // === Enable fields for "Update Player" ===
            else if (newToggle == updatePlayerRadio) {
                teamNameField.setDisable(false);
                playerNameField.setDisable(false);
                playerRoleDropdown.setDisable(true); // Role and jersey shouldn't be changed
                jerseyField.setDisable(true);
                matchesField.setDisable(false);
                runsField.setDisable(false);
                wicketsField.setDisable(false);
                catchesField.setDisable(false);
            }

            // === Enable fields for "Delete Player" ===
            else if (newToggle == deletePlayerRadio) {
                teamNameField.setDisable(false);
                playerNameField.setDisable(false);
            }

            validateFields(); // Re-check inputs to enable Enter button if needed
        });
    }

    /**
     * Attaches listeners to all relevant input fields so that
     * the form can dynamically validate user input as it is typed.
     * When any field changes, it triggers {@code validateFields()},
     * which decides whether the Enter button should be enabled.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private void setupValidationListeners() {
        // Define a shared validator listener for all text fields
        ChangeListener<String> validator = (obs, oldVal, newVal) -> validateFields();

        // Attach the validator to each input field
        teamNameField.textProperty().addListener(validator);      // Validate on team name input
        teamWinsField.textProperty().addListener(validator);      // Validate on team wins input
        playerNameField.textProperty().addListener(validator);    // Validate on player name input
        jerseyField.textProperty().addListener(validator);        // Validate on jersey number input
        matchesField.textProperty().addListener(validator);       // Validate on matches input
        runsField.textProperty().addListener(validator);          // Validate on runs input
        wicketsField.textProperty().addListener(validator);       // Validate on wickets input
        catchesField.textProperty().addListener(validator);       // Validate on catches input

        // Separate listener for the dropdown since it uses a value property
        playerRoleDropdown.valueProperty().addListener((obs, oldVal, newVal) -> validateFields());
    }

    /**
     * Validates user input based on the currently selected input option.
     * This method enables the Enter button only if all required fields
     * for the selected action are correctly filled and properly formatted.
     * It supports separate validation rules for adding, updating, and deleting
     * teams and players by checking whether values are non-empty and numeric.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private void validateFields() {
        Toggle selected = inputToggle.getSelectedToggle(); // Get the selected input radio button
        boolean valid = false; // Tracks whether the current form is valid

        // === Validation for "Add Team" or "Update Team" ===
        if (selected == addTeamRadio || selected == updateTeamRadio) {
            valid = isText(teamNameField.getText()) && isInteger(teamWinsField.getText());
        }

        // === Validation for "Remove Team" ===
        else if (selected == removeTeamRadio) {
            valid = isText(teamNameField.getText());
        }

        // === Validation for "Add Player" ===
        else if (selected == addPlayerRadio) {
            valid = isText(playerNameField.getText()) &&
                    playerRoleDropdown.getValue() != null &&
                    isInteger(jerseyField.getText()) &&
                    isInteger(matchesField.getText()) &&
                    isInteger(runsField.getText()) &&
                    isInteger(wicketsField.getText()) &&
                    isInteger(catchesField.getText()) &&
                    isText(teamNameField.getText());
        }

        // === Validation for "Update Player" ===
        else if (selected == updatePlayerRadio) {
            valid = isText(playerNameField.getText()) &&
                    isText(teamNameField.getText()) &&
                    isInteger(matchesField.getText()) &&
                    isInteger(runsField.getText()) &&
                    isInteger(wicketsField.getText()) &&
                    isInteger(catchesField.getText());
        }

        // === Validation for "Delete Player" ===
        else if (selected == deletePlayerRadio) {
            valid = isText(playerNameField.getText()) &&
                    isText(teamNameField.getText());
        }

        // Enable or disable the Enter button based on validation result
        enterButton.setDisable(!valid);
    }

    // === Output Menu Logic ===

    /**
     * Configures the behavior of the output menu radio buttons.
     * Depending on the selected option, this method enables or disables
     * the appropriate fields (team/player names) and ensures the Print
     * button is only active when valid input is detected.
     * It also attaches live validation listeners to the player and team
     * name fields to keep the Print button responsive.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private void setupOutputMenuHandlers() {
        // Add listener to the output toggle group to react to selection changes
        outputToggle.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            // Reset all output-related fields
            outputTeamNameField.setDisable(true);
            outputPlayerNameField.setDisable(true);
            printButton.setDisable(true);

            // === For outputs that don’t require user input (e.g., Dream Team, Top 3s) ===
            if (newToggle == overallDataRadio ||
                    newToggle == topBatsmanRadio ||
                    newToggle == topBowlerRadio ||
                    newToggle == dreamTeamRadio ||
                    newToggle == totalWinsRadio) {
                printButton.setDisable(false); // Enable Print immediately
            }
            // === For outputs that require team/player input ===
            else {
                outputTeamNameField.setDisable(false);
                outputPlayerNameField.setDisable(false);
                validateOutputFields(); // Check input validity before enabling Print
            }
        });

        // Attach validation listeners to team/player name fields for real-time validation
        ChangeListener<String> validator = (obs, oldVal, newVal) -> validateOutputFields();
        outputTeamNameField.textProperty().addListener(validator);
        outputPlayerNameField.textProperty().addListener(validator);
    }

    /**
     * Validates the team and player name inputs for output-related queries
     * that require specific player statistics (e.g., total runs, wickets, etc.).
     * This method ensures that the Print button is only enabled when
     * both the team name and player name fields are filled with valid text.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private void validateOutputFields() {
        Toggle selected = outputToggle.getSelectedToggle(); // Get the currently selected output option

        // === Only validate for outputs that require both team and player input ===
        if (selected == totalRunsRadio ||
                selected == totalWicketsRadio ||
                selected == totalCatchesRadio ||
                selected == totalMatchesRadio) {

            // Check if both fields contain valid, non-empty text
            boolean valid = isText(outputTeamNameField.getText()) &&
                    isText(outputPlayerNameField.getText());

            // Enable or disable the Print button based on validation
            printButton.setDisable(!valid);
        }
    }

    // === Utility Validation Methods ===

    /**
     * Checks if the given string is non-null and contains only letters and spaces.
     * Used to validate team names and player names.
     *
     * @param s The string to check.
     * @return true if the string is valid text; false otherwise.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private boolean isText(String s) {
        return s != null && s.matches("[A-Za-z ]+");
    }

    /**
     * Checks if the given string is non-null and consists only of digits.
     * Used to validate numeric input fields like jersey, runs, wickets, etc.
     *
     * @param s The string to check.
     * @return true if the string is a valid integer; false otherwise.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private boolean isInteger(String s) {
        return s != null && s.matches("\\d+");
    }

    // === Event Handlers ===

    /**
     * Handles the "Enter" button action for the input menu.
     * Based on the selected radio button, this method performs the
     * appropriate operation (add/update/remove team or player),
     * collects inputs from the form, calls the Data backend,
     * and displays the result in the GUI console.
     *
     * @param event The ActionEvent triggered by clicking the Enter button.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @FXML
    private void handleEnterButton(ActionEvent event) {
        String result = ""; // Holds the message returned from the data operation

        // === Add Team ===
        if (addTeamRadio.isSelected()) {
            result = data.addTeam(
                    teamNameField.getText().trim(),
                    Integer.parseInt(teamWinsField.getText().trim())
            );
        }

        // === Update Team Wins ===
        else if (updateTeamRadio.isSelected()) {
            result = data.updateTeamWins(
                    teamNameField.getText().trim(),
                    Integer.parseInt(teamWinsField.getText().trim())
            );
        }

        // === Remove Team ===
        else if (removeTeamRadio.isSelected()) {
            result = data.removeTeam(teamNameField.getText().trim());
        }

        // === Add Player ===
        else if (addPlayerRadio.isSelected()) {
            result = data.addPlayer(
                    playerNameField.getText().trim(),
                    teamNameField.getText().trim(),
                    Role.valueOf(playerRoleDropdown.getValue()),
                    Integer.parseInt(jerseyField.getText().trim()),
                    Integer.parseInt(matchesField.getText().trim()),
                    Integer.parseInt(runsField.getText().trim()),
                    Integer.parseInt(wicketsField.getText().trim()),
                    Integer.parseInt(catchesField.getText().trim())
            );
        }

        // === Update Player Stats ===
        else if (updatePlayerRadio.isSelected()) {
            // Gather updated values for matches, runs, wickets, and catches
            Map<String, Integer> updates = new HashMap<>();
            updates.put("Matches", Integer.parseInt(matchesField.getText().trim()));
            updates.put("Runs", Integer.parseInt(runsField.getText().trim()));
            updates.put("Wickets", Integer.parseInt(wicketsField.getText().trim()));
            updates.put("Catches", Integer.parseInt(catchesField.getText().trim()));

            result = data.updatePlayerStats(
                    playerNameField.getText().trim(),
                    teamNameField.getText().trim(),
                    updates
            );
        }

        // === Delete Player ===
        else if (deletePlayerRadio.isSelected()) {
            result = data.deletePlayer(
                    playerNameField.getText().trim(),
                    teamNameField.getText().trim()
            );
        }

        // Display the result in the GUI output console
        appendToConsole(result);
    }

    /**
     * Handles the "Print" button action from the output menu.
     * Based on the selected output radio button, this method calls the
     * corresponding backend method in Data.java and displays the result
     * in the GUI console. It supports both general outputs and
     * specific player stat queries.
     *
     * @param event The ActionEvent triggered by clicking the Print button.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @FXML
    private void handlePrintButton(ActionEvent event) {

        // === Display All Teams and Players ===
        if (overallDataRadio.isSelected()) {
            appendToConsole(data.displayTeamsAndPlayers());
        }

        // === Display Top 3 Batsmen by Runs ===
        else if (topBatsmanRadio.isSelected()) {
            appendToConsole(data.displayTopPlayers("Runs", 3));
        }

        // === Display Top 3 Bowlers by Wickets ===
        else if (topBowlerRadio.isSelected()) {
            appendToConsole(data.displayTopPlayers("Wickets", 3));
        }

        // === Display Dream Team (Top 6 Batsmen + Top 5 Bowlers) ===
        else if (dreamTeamRadio.isSelected()) {
            appendToConsole(data.displayDreamTeam());
        }

        // === Display Win Count for All Teams ===
        else if (totalWinsRadio.isSelected()) {
            appendToConsole(data.displayTeamWins());
        }

        // === Display Individual Player Stat ===
        else {
            String team = outputTeamNameField.getText().trim();
            String player = outputPlayerNameField.getText().trim();

            // Display total runs
            if (totalRunsRadio.isSelected()) {
                appendToConsole(data.displayPlayerStat(player, team, "Runs"));
            }

            // Display total wickets
            else if (totalWicketsRadio.isSelected()) {
                appendToConsole(data.displayPlayerStat(player, team, "Wickets"));
            }

            // Display total catches
            else if (totalCatchesRadio.isSelected()) {
                appendToConsole(data.displayPlayerStat(player, team, "Catches"));
            }

            // Display total matches
            else if (totalMatchesRadio.isSelected()) {
                appendToConsole(data.displayPlayerStat(player, team, "Matches"));
            }
        }
    }

    /**
     * Handles the "Save" button from the File menu.
     * Opens a file chooser dialog and allows the user to select
     * a destination to save the current data in CSV format.
     * Displays the result message in the console output.
     *
     * @param event The ActionEvent triggered by clicking the Save option.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @FXML
    private void handleSaveCSV(ActionEvent event) {
        FileChooser fileChooser = new FileChooser(); // Create a file chooser dialog
        fileChooser.setTitle("Save CSV File"); // Set dialog title
        File file = fileChooser.showSaveDialog(null); // Open save dialog

        if (file != null) {
            String result = data.saveToCSV(file.getAbsolutePath()); // Save data to the selected file
            appendToConsole(result); // Show result in console
        }
    }

    /**
     * Handles the "Load" button from the File menu.
     * Opens a file chooser dialog and allows the user to select
     * a CSV file to load data from. The data replaces any
     * previously loaded data and a result message is displayed.
     *
     * @param event The ActionEvent triggered by clicking the Load option.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @FXML
    private void handleLoadCSV(ActionEvent event) {
        FileChooser fileChooser = new FileChooser(); // Create a file chooser dialog
        fileChooser.setTitle("Load CSV File"); // Set dialog title
        File file = fileChooser.showOpenDialog(null); // Open load dialog

        if (file != null) {
            String result = data.loadFromCSV(file.getAbsolutePath()); // Load data from the selected file
            appendToConsole(result); // Show result in console
        }
    }

    /**
     * Handles the "Quit" option from the File menu.
     * Immediately terminates the application.
     *
     * @param event The ActionEvent triggered by selecting Quit.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @FXML
    private void handleQuit(ActionEvent event) {
        System.exit(0); // Exit the application with status code 0 (normal)
    }

    /**
     * Displays an informational "About" dialog box.
     * Provides project credits including author names, IDs, and tutorials.
     *
     * @param event The ActionEvent triggered by selecting About.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @FXML
    private void handleAbout(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Cricket Score Tracker");

        String content = """
        Developed for CPSC 233 – Winter 2025
        University of Calgary

        Built by:
        • Muhammad Ahmad – 30239993 – TUT02
          Email: ahmad.ahmad1@ucalgary.ca

        • Muhammad Zohaib Talat – 30257908 – TUT02
          Email: muhammadzohaib.talat@ucalgary.ca

        • Zonaira Omar – 30215560 – TUT14
          Email: zonaira.omar@ucalgary.ca

        This GUI-based Java application allows users to manage
        cricket teams and players, track stats, and analyze performance
        through an intuitive interface with file save/load support.
        
        V2.0
        """;

        alert.setContentText(content);
        alert.showAndWait();
    }

    /**
     * Replaces the console output area with a new message.
     * Clears any previous content and appends the provided string.
     *
     * @param message The message to display in the console output.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private void appendToConsole(String message) {
        consoleOutput.getChildren().clear(); // Clear existing console content
        Text textNode = new Text(message + "\n"); // Create a new text node
        consoleOutput.getChildren().add(textNode); // Add the message to the console
        consoleOutput.layout(); // Re-render the console area
    }
}