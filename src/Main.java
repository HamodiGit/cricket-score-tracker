//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 18-April-2025
import java.util.*;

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
            String result = data.loadFromCSV(args[0]);
            System.out.println(result);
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
                    System.out.println(data.addTeam(newTeam, matchesWon));
                }
                case 2 -> {
                    // Update wins for an existing team
                    System.out.print("Enter Team Name: ");
                    String teamToUpdate = scanner.nextLine();
                    System.out.print("Enter Updated Number of Matches Won: ");
                    int newWins = Integer.parseInt(scanner.nextLine());
                    System.out.println(data.updateTeamWins(teamToUpdate, newWins));
                }
                case 3 -> {
                    // Remove a team
                    System.out.print("Enter Team Name to Remove: ");
                    String teamNameToRemove = scanner.nextLine();
                    System.out.println(data.removeTeam(teamNameToRemove));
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

                    System.out.println(data.addPlayer(playerName, teamName, role, jersey, matches, runs, wickets, catches));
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
                        System.out.print("Enter value to replace for " + stat + ": ");
                        updates.put(stat, Integer.parseInt(scanner.nextLine()));
                    }
                    System.out.println(data.updatePlayerStats(pName, tName, updates));
                }
                case 6 -> {
                    // Delete player from a team
                    System.out.print("Enter Player Name: ");
                    String playerNameToDelete = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String teamNameToDelete = scanner.nextLine();
                    System.out.println(data.deletePlayer(playerNameToDelete, teamNameToDelete));
                }
                case 7 -> outputMenu(scanner, data); // Go to output/statistics menu
                case 8 -> {
                    // Save data to file
                    System.out.print("Enter filename to save (e.g., data.csv): ");
                    String filename = scanner.nextLine();
                    System.out.println(data.saveToCSV(filename));
                }
                case 9 -> {
                    // Load data from file
                    System.out.print("Enter filename to load (e.g., data.csv): ");
                    String filename = scanner.nextLine();
                    System.out.println(data.loadFromCSV(filename));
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
    public static void outputMenu(Scanner scanner, Data data) {
        final int RETURN_TO_MAIN_MENU = 10;
        int outputChoice = -1;

        do {
            // Display output/statistics menu
            System.out.println("\n********************** Output Menu **********************\n");

            System.out.println("1) Output Overall Data (Total Teams & Players in them)");
            System.out.println("2) Output Top 3 Batsmen");
            System.out.println("3) Output Top 3 Bowlers");
            System.out.println("4) Lifetime Runs Scored by a Specific Player");
            System.out.println("5) Total Wickets Taken Throughout Career");
            System.out.println("6) Total Matches Played by a Player");
            System.out.println("7) Catches taken by a Player");
            System.out.println("8) Total Matches Won by Each Team");
            System.out.println("9) Dream Team (Top Players from Available Team)\n");

            System.out.println(RETURN_TO_MAIN_MENU + ") Return to Main Menu");
            System.out.println("************************************************************\n");

            System.out.print("Enter your choice: ");

            try {
                // Parse user input into integer choice
                outputChoice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            // Process user choice
            switch (outputChoice) {
                case 1 -> System.out.println(data.displayTeamsAndPlayers()); // Show all teams and their players
                case 2 -> data.getTopPlayers("Runs", 3).forEach(System.out::println); // Top 3 batsmen by runs
                case 3 -> data.getTopPlayers("Wickets", 3).forEach(System.out::println); // Top 3 bowlers by wickets
                case 4, 5, 6, 7 -> {
                    System.out.print("Enter Player Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String team = scanner.nextLine();

                    String stat = switch (outputChoice) {
                        case 4 -> "Runs";
                        case 5 -> "Wickets";
                        case 6 -> "Matches";
                        case 7 -> "Catches";
                        default -> "";
                    };

                    System.out.println(data.displayPlayerStat(name, team, stat));
                }
                case 8 -> System.out.println(data.displayTeamWins()); // Show win count for all teams
                case 9 -> System.out.println(data.displayDreamTeam()); // Display dream team
                case RETURN_TO_MAIN_MENU -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (outputChoice != RETURN_TO_MAIN_MENU);
    }
}
