//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.Scanner;

// משחק משולב של שחקן עצמאי מול שחקן המנוהל על ידי המשתמש
public class UserGame extends Game {
    private final Scanner scanner;

    public UserGame(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void startGame() {
        Player playerX = new SelfPlayer(Mark.X, this);
        Player playerO = new UserPlayer(Mark.O, this, scanner);
        Thread threadX = new Thread(playerX);
        Thread threadO = new Thread(playerO);

        threadX.start();
        threadO.start();

        try {
            threadX.join();
            threadO.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
