import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=========================================");
            System.out.println("          H A N G M A N   G A M E        ");
            System.out.println("=========================================");
            System.out.println("  [1] Play Game");
            System.out.println("  [2] Show All Records");
            System.out.println("  [3] Show Leaderboard");
            System.out.println("  [4] Exit");
            System.out.println("=========================================");
            System.out.print("Enter your choice: ");
            while (!input.hasNextInt()) {
                input.next();
                System.out.print("Invalid input. Enter a valid choice: ");
            }
            choice = input.nextInt();
            if (choice == 1) {
                System.out.print("\nEnter player name: ");
                String name = input.next();
                HangmanGame game = new HangmanGame(name);
                game.startGame();
            } else if (choice == 2) {
                RecordManager.showRecords();
            } else if (choice == 3) {
                RecordManager.showLeaderboard();
            } else if (choice == 4) {
                System.out.println("\n=========================================");
                System.out.println("      Thank you for playing! Goodbye.    ");
                System.out.println("=========================================\n");
            } else {
                System.out.println(">> Invalid choice. Please select from 1 to 4.");
            }
        } while (choice != 4);
    }
}