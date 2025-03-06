import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n***************************************");
            System.out.println("Cricket Score Tracker - Main Menu");
            System.out.println("1) Add Team Name");
            System.out.println("2) Add Player Data");
            System.out.println("3) Add Additional Data");
            System.out.println("4) Go to Output Menu");
            System.out.println("5) Exit Program");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    Data.addMainData(scanner);
                    break;
                case 2:
                    Data.addPlayerInfo(scanner);
                    break;
                case 3:
                    Data.updatePlayerStats(scanner);
                    break;
                case 4:
                    outputMenu(scanner);
                    break;
                case 5:
                    System.out.println("Exiting... Thank you for using Cricket Score Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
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
            System.out.println("7) Catches taken by a player" );
            System.out.println("8) Total Matches Won by Each Team");
            System.out.println("9) Dream Team (Top Players from Any Team)");
            System.out.println("10) Return to Main Menu");
            System.out.print("Enter your choice: ");

            outputChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (outputChoice) {
                case 1:
                    //Data.displayMatchSummary();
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
                    Data.displayPlayerStat(playerName, "Runs Scored");
                    break;
                case 5:
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, "Wickets");
                    break;
                case 6:
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, "Matches Played");
                    break;
                case 7:
                    System.out.print("Enter Player Name: ");
                    playerName = scanner.nextLine();
                    Data.displayPlayerStat(playerName, "Catches");
                    break;
                case 8:
                    //Data.displayDreamTeam();
                    break;
                case 9:
                    System.out.println("Returning to Main Menu...");
                    break;
                case 10:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (outputChoice != 9);
    }

}
