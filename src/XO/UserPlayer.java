//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.Scanner;

// שחקן המנוהל על ידי המשתמש וקורא קואורדינטות לתא פנוי בתורו
public class UserPlayer extends Player {
    private final Scanner scanner;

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
                    int row = scanner.nextInt();
                    int col = scanner.nextInt();
                    if (!game.makeMove(row, col, mark) && !game.isGameOver() && !game.isBoardFull()) {
                        System.out.println("Invalid cell or already occupied, try again.");
                    }
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
