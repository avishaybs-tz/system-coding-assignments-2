//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.Scanner;

// מחלקה ראשית הבוחרת מצב משחק, ומריצה אותו ומדפיסה את המנצח
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select game mode:");
        System.out.println("1 - Two autonomous players (Self vs Self)");
        System.out.println("2 - Autonomous player vs User (Self vs User)");

        int choice = scanner.hasNextInt() ? scanner.nextInt() : 1;
        Game game = (choice == 2) ? new UserGame(scanner) : new SelfGame();

        game.startGame();

        if (game.getWinner() != null) {
            System.out.println("Winner: " + game.getWinner());
        } else {
            System.out.println("Game ended with no winner.");
        }
    }
}
