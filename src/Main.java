//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 28-March-2025
import java.util.Scanner;
/**
 * Main class for the Cricket Score Tracker program.
 * Handles user interaction through a menu-based system.
 * Allows users to manage teams, players, and view statistics.
 *
 * @author Muhammad Ahmad, Muhammad Zohaib Talat, Zonaira Omar
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca, muhammadzohaib.talat@ucalgary.ca, zonaira.omar@ucalgary.ca
 */
public class Main {
    /**
     * Main method for the Cricket Score Tracker program.
     * This method displays the main menu, handles user input,
     * and calls the appropriate functions for managing teams, players, and stats.
     * The menu operates in a loop until the user chooses to exit.
     *
     * @param args Optional command-line argument: CSV filename to load data at startup.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public static void main(String[] args) {
        // Constant for the menu option to exit the program
        final int EXIT_OPTION = 10;

        // Initialize input scanner and core data handler
        Scanner scanner = new Scanner(System.in);
        Data data = new Data();

        // Optional command-line support to load CSV at startup
        if (args.length > 0) {
            String filename = args[0];
            System.out.println("Loading data from startup file: " + filename);
            data.loadFromCSV(filename);
        }

        int choice = -1;

        do {
            // Display main menu options
            System.out.println("\n***************************************");
            System.out.println("Cricket Score Tracker - Main Menu\n");

            // Menu Sections
            System.out.println("Input Menu:");
            System.out.println("1) Add Team");
            System.out.println("2) Update Team Matches Won");
            System.out.println("3) Remove Team");
            System.out.println("4) Add Player to Team");
            System.out.println("5) Update Player Stats");
            System.out.println("6) Delete Player Data\n");

            System.out.println("Output Menu:");
            System.out.println("7) Go to Output Menu\n");

            System.out.println("File Saving/Loading Menu:");
            System.out.println("8) Save Data to CSV File");
            System.out.println("9) Load Data from CSV File\n");

            System.out.println(EXIT_OPTION + ") Exit Program");
            System.out.println("***************************************\n");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            // Handle user choice using switch-case
            switch (choice) {
                case 1 -> {
                    // Team addition
                    System.out.print("Enter Team Name: ");
                    String newTeam = scanner.nextLine();
                    System.out.print("Enter Number of Matches Won: ");
                    int matchesWon = Integer.parseInt(scanner.nextLine());
                    data.addTeam(newTeam, matchesWon);
                }
                case 2 -> {
                    // Update wins for an existing team
                    System.out.print("Enter Team Name: ");
                    String teamToUpdate = scanner.nextLine();
                    System.out.print("Enter Updated Number of Matches Won: ");
                    int newWins = Integer.parseInt(scanner.nextLine());
                    data.updateTeamWins(teamToUpdate, newWins);
                }
                case 3 -> {
                    // Remove a team
                    System.out.print("Enter Team Name to Remove: ");
                    String teamNameToRemove = scanner.nextLine();
                    data.removeTeam(teamNameToRemove);
                }
                case 4 -> {
                    // Add player to a team
                    System.out.print("Enter Player Name: ");
                    String playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String teamName = scanner.nextLine();
                    System.out.print("Enter Role (Batsman, Bowler, AllRounder, Wicketkeeper): ");
                    Role role;
                    try {
                        role = Role.valueOf(scanner.nextLine());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid role entered. Please use the exact spelling.");
                        break;
                    }

                    // Player statistics
                    System.out.print("Enter Jersey Number: ");
                    int jersey = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Number of Matches Played: ");
                    int matches = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Runs Scored: ");
                    int runs = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Wickets Taken: ");
                    int wickets = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter Catches Taken: ");
                    int catches = Integer.parseInt(scanner.nextLine());

                    data.addPlayer(playerName, teamName, role, jersey, matches, runs, wickets, catches);
                }
                case 5 -> {
                    // Update individual player stats
                    System.out.print("Enter Player Name: ");
                    String pName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String tName = scanner.nextLine();

                    // Loop through each stat to update
                    Map<String, Integer> updates = new HashMap<>();
                    for (String stat : List.of("Matches", "Runs", "Wickets", "Catches")) {
                        System.out.print("Enter value to add for " + stat + " (or 0): ");
                        updates.put(stat, Integer.parseInt(scanner.nextLine()));
                    }
                    data.updatePlayerStats(pName, tName, updates);
                }
                case 6 -> {
                    // Delete player from a team
                    System.out.print("Enter Player Name: ");
                    String playerNameToDelete = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String teamNameToDelete = scanner.nextLine();
                    data.deletePlayer(playerNameToDelete, teamNameToDelete);
                }
                case 7 -> outputMenu(scanner, data); // Go to output/statistics menu
                case 8 -> {
                    // Save data to file
                    System.out.print("Enter filename to save (e.g., data.csv): ");
                    String filename = scanner.nextLine();
                    data.saveToCSV(filename, scanner);
                }
                case 9 -> {
                    // Load data from file
                    System.out.print("Enter filename to load (e.g., data.csv): ");
                    String filename = scanner.nextLine();
                    data.loadFromCSV(filename);
                }
                case EXIT_OPTION -> System.out.println("Exiting... Thank you for using Cricket Score Tracker!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != EXIT_OPTION);
    }

    /**
     * Displays the Output Menu for the Cricket Score Tracker.
     * This menu allows users to view various statistics, including team and player performance.
     * Users can select different options to retrieve and display stored data.
     *
     * @param scanner A Scanner object to handle user input.
     * @author Muhammad Zohaib Talat
     * @version 1.0
     * @email muhammadzohaib.talat@ucalgary.ca
     */
    public static void outputMenu(Scanner scanner) {
        int outputChoice; // Stores the user menu selection

        do {
            // Display the Output Menu
            System.out.println("\n********** Output Menu **********");
            System.out.println("1) Output Overall Data (Total Teams & Players in them)");
            System.out.println("2) Output Top 3 Batsmen");
            System.out.println("3) Output Top 3 Bowlers");
            System.out.println("4) Lifetime Runs Scored by a Specific Player");
            System.out.println("5) Total Wickets Taken Throughout Career");
            System.out.println("6) Total Matches Played by a Player");
            System.out.println("7) Catches taken by a Player");
            System.out.println("8) Total Matches Won by Each Team");
            System.out.println("9) Dream Team (Top Players from Available Team)");
            System.out.println("10) Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                outputChoice = scanner.nextInt(); // Read user input
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number."); // Handle invalid input
                scanner.nextLine(); // Clear input buffer
                continue; // Restart loop
            }

            // Process the user menu selection
            switch (outputChoice) {
                case 1:
                    // Display all teams and players
                    Data.displayTeams();
                    break;
                case 2:
                    // Display top 3 batsmen based on total runs scored
                    System.out.println("\nTop 3 Batsmen:");
                    Data.displayTopPlayers("Runs Scored");
                    break;
                case 3:
                    // Display top 3 bowlers based on total wickets taken
                    System.out.println("\nTop 3 Bowlers:");
                    Data.displayTopPlayers("Wickets");
                    break;
                case 4:
                    // Retrieve and display a player's total career runs
                    System.out.print("Enter Player Name: ");
                    String playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String teamName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, teamName, "Runs Scored");
                    break;
                case 5:
                    // Retrieve and display a player's total wickets taken
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    teamName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, teamName, "Wickets");
                    break;
                case 6:
                    // Retrieve and display the total matches played by a player
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    teamName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, teamName, "Matches Played");
                    break;
                case 7:
                    // Retrieve and display the total catches taken by a player
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    teamName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, teamName, "Catches");
                    break;
                case 8:
                    // Display the number of matches won by each team
                    System.out.println("Displaying Team Wins...");
                    Data.displayTeamWins();
                    break;
                case 9:
                    // Generate and display a "Dream Team" based on player performance
                    System.out.println("Generating Dream Team...");
                    Data.displayDreamTeam();
                    break;
                case 10:
                    // Return to the main menu
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    // Handle invalid menu selection
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (true); // Loop continues until user selects "Return to Main Menu"
    }
}
