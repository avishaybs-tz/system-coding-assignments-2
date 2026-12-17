//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose game mode: 1 - Two self players, 2 - Self player vs User");
        int choice = sc.nextInt();
        Game game = (choice == 2) ? new UserGame(sc) : new SelfGame();
        game.startGame();
        if (game.getWinner() != null) {
            System.out.println("Winner is: " + game.getWinner());
        }
    }
}
