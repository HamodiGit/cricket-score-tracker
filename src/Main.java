//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908, TUT02
//Date: 06-March-2025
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
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input
        int choice = -1; // Stores user menu selection

        do {
            // Display the main menu options
            System.out.println("\n***************************************");
            System.out.println("Cricket Score Tracker - Main Menu");
            System.out.println("1) Add Team");
            System.out.println("2) Update Team Matches Won");
            System.out.println("3) Remove Team");
            System.out.println("4) Add Player to Team");
            System.out.println("5) Update Player Stats");
            System.out.println("6) Delete Player Data");
            System.out.println("7) Go to Output Menu");
            System.out.println("8) Exit Program");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt(); // Read user choice
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number."); // Handle non-numeric input
                scanner.nextLine(); // Clear invalid input
                continue; // Restart loop
            }

            // Handle user selection using a switch statement
            switch (choice) {
                case 1:
                    // Adding a new team
                    System.out.print("Enter Team Name: ");
                    String newTeam = scanner.nextLine();
                    System.out.print("Enter Number of Matches Won: ");
                    int matchesWon = scanner.nextInt();
                    scanner.nextLine();
                    Data.addTeam(newTeam, matchesWon); // Call method to add team
                    break;
                case 2:
                    // Updating the number of matches won for an existing team
                    System.out.print("Enter Team Name: ");
                    String teamToUpdate = scanner.nextLine();
                    System.out.print("Enter Updated Number of Matches Won: ");
                    int newWins = scanner.nextInt();
                    scanner.nextLine();
                    Data.updateTeamWins(teamToUpdate, newWins); // Call method to update team wins
                    break;
                case 3:
                    // Deleting team data
                    System.out.print("Enter Team Name to Remove: ");
                    String teamNameToRemove = scanner.nextLine();
                    Data.removeTeam(teamNameToRemove);  // Call the removeTeam method
                    break;
                case 4:
                    // Adding a player to a team
                    System.out.print("Enter Player Name: ");
                    String playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String teamName = scanner.nextLine();
                    System.out.print("Enter Role (Batsman, Bowler, All-Rounder, Wicketkeeper): ");
                    String role = scanner.nextLine();
                    System.out.print("Enter Jersey Number: ");
                    int jersey = scanner.nextInt();
                    System.out.print("Enter Number of Matches Played: ");
                    int matches = scanner.nextInt();
                    System.out.print("Enter Runs Scored: ");
                    int runs = scanner.nextInt();
                    System.out.print("Enter Wickets Taken: ");
                    int wickets = scanner.nextInt();
                    System.out.print("Enter Catches Taken: ");
                    int catches = scanner.nextInt();
                    scanner.nextLine();
                    Data.addPlayer(playerName, teamName, role, jersey, matches, runs, wickets, catches);
                    break;
                case 5:
                    // Updating player statistics
                    Data.updatePlayerStats(scanner);
                    break;
                case 6:
                    // Deleting player data
                    System.out.print("Enter Player Name: ");
                    String playerNameToDelete = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String teamNameToDelete = scanner.nextLine();
                    Data.deletePlayer(playerNameToDelete, teamNameToDelete);  // Call delete method
                    break;
                case 7:
                    // Navigating to the Output Menu
                    outputMenu(scanner);
                    break;
                case 8:
                    // Exiting the program
                    System.out.println("Exiting... Thank you for using Cricket Score Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again."); // Handle invalid menu selection
            }
        } while (choice != 8); // Continue until user selects "Exit"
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
