//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.Scanner;

public class UserPlayer extends Player {
    private Scanner scanner;

    public UserPlayer(Mark mark, Game game, Scanner scanner) {
        super(mark, game);
        this.scanner = scanner;
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            if (game.isBoardFull()) {
                System.out.println("Board is full");


                break;
            }
            if (game.getTurn() == mark) {
                System.out.print("Enter row and col (0-4) for " + mark + ": ");
                if (scanner.hasNextInt()) {
                    int r = scanner.nextInt();
                    int c = scanner.nextInt();
                    if (!game.makeMove(r, c, mark) && !game.isGameOver() && !game.isBoardFull()) {
                        System.out.println("Invalid move, try again.");
                    }
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
