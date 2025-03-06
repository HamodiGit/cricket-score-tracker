import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n***************************************");
            System.out.println("Cricket Score Tracker - Main Menu");
            System.out.println("1) Add Team");
            System.out.println("2) Update Team Matches Won");
            System.out.println("3) Add Player to Team");
            System.out.println("4) Update Player Stats");
            System.out.println("5) Go to Output Menu");
            System.out.println("6) Exit Program");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Team Name: ");
                    String newTeam = scanner.nextLine();
                    System.out.print("Enter Number of Matches Won: ");
                    int matchesWon = scanner.nextInt();
                    scanner.nextLine();
                    Data.addTeam(newTeam, matchesWon);
                    break;
                case 2:
                    System.out.print("Enter Team Name: ");
                    String teamToUpdate = scanner.nextLine();
                    System.out.print("Enter Updated Number of Matches Won: ");
                    int newWins = scanner.nextInt();
                    scanner.nextLine();
                    Data.updateTeamWins(teamToUpdate, newWins);
                    break;
                case 3:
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
                    scanner.nextLine(); // Consume newline

                    Data.addPlayer(playerName, teamName, role, jersey, matches, runs, wickets, catches);
                    break;
                case 4:
                    Data.updatePlayerStats(scanner);
                    break;
                case 5:
                    outputMenu(scanner);
                    break;
                case 6:
                    System.out.println("Exiting... Thank you for using Cricket Score Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);
    }

    public static void outputMenu(Scanner scanner) {
        int outputChoice;
        do {
            System.out.println("\n********** Output Menu **********");
            System.out.println("1) Output Overall Data (Total Teams & Players in them)");
            System.out.println("2) Output Top 3 Batsmen");
            System.out.println("3) Output Top 3 Bowlers");
            System.out.println("4) Lifetime Runs Scored by a Specific Player");
            System.out.println("5) Total Wickets Taken Throughout Career");
            System.out.println("6) Total Matches Played by a Player");
            System.out.println("7) Catches taken by a Player");
            System.out.println("8) Total Matches Won by Each Team");
            System.out.println("9) Dream Team (Top Players from Any Team)");
            System.out.println("10) Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                outputChoice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (outputChoice) {
                case 1:
                    Data.displayTeams();
                    break;
                case 2:
                    System.out.println("\nTop 3 Batsmen:");
                    Data.displayTopPlayers("Runs Scored");
                    break;
                case 3:
                    System.out.println("\nTop 3 Bowlers:");
                    Data.displayTopPlayers("Wickets");
                    break;
                case 4:
                    System.out.print("Enter Player Name: ");
                    String playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    String teamName = scanner.nextLine();  // Get the team name from the user
                    Data.displayPlayerStat(playerName, teamName, "Runs Scored"); // Pass both playerName & teamName
                    break;
                case 5:
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    teamName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, teamName, "Wickets");
                    break;
                case 6:
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    teamName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, teamName, "Matches Played");
                    break;
                case 7:
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    System.out.print("Enter Team Name: ");
                    teamName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, teamName, "Catches");
                    break;
                case 8:
                    System.out.println("Displaying Team Wins...");
                    Data.displayTeamWins();
                    break;
                case 9:
                    System.out.println("Generating Dream Team...");
                    Data.displayDreamTeam();
                    break;
                case 10:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (true);
    }
}
