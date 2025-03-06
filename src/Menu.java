import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n***************************************");
            System.out.println("Cricket Score Tracker - Main Menu");
            System.out.println("1) Add Main Data");
            System.out.println("2) Add Player Performance Data");
            System.out.println("3) Output Match Summary");
            System.out.println("4) Output Player Rankings");
            System.out.println("5) Exit Program");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    Data.addMainData(scanner);
                    break;
                case 2:
                    Data.addPlayerPerformance(scanner);
                    break;
                case 3:
                    Data.displayMatchSummary();
                    break;
                case 4:
                    Data.displayPlayerRankings();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you for using Cricket Score Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
