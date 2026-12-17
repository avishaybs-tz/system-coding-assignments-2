//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.List;
import java.util.Random;

// שחקן עצמאי הממתין 500ms בכל איטרציה ובוחר תא פנוי אקראי בתורו
public class SelfPlayer extends Player {
    
    private final Random random;

    public SelfPlayer(Mark mark, Game game) {
        super(mark, game);
        this.random = new Random();
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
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
                    List<Cell> freeCells = game.getFreeCells();
                    if (freeCells.isEmpty()) {
                        System.out.println("Board is full");
                        break;
                    }
                    Cell chosen = freeCells.get(random.nextInt(freeCells.size()));
                    game.makeMove(chosen.getRow(), chosen.getCol(), mark);
                }
            }
        }
    }
}