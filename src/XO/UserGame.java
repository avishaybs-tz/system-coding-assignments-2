//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.Scanner;

public class UserGame extends Game {
    private Scanner scanner;

    public UserGame(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void startGame() {
        Player p1 = new SelfPlayer(Mark.X, this);
        Player p2 = new UserPlayer(Mark.O, this, scanner);
        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
