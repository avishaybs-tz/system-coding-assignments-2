//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.List;
import java.util.Random;

public class SelfPlayer extends Player {
    private Random random = new Random();

    public SelfPlayer(Mark mark, Game game) {
        super(mark, game);
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }
            synchronized (game) {
                if (game.isGameOver()) {
                    break;
                }
                if (game.isBoardFull()) {
                    System.out.println("Board is full");
                    break;
                }
                if (game.getTurn() == mark) {
                    List<Cell> free = game.getFreeCells();
                    Cell chosen = free.get(random.nextInt(free.size()));
                    game.makeMove(chosen.getRow(), chosen.getCol(), mark);
                }
            }
        }
    }
}
