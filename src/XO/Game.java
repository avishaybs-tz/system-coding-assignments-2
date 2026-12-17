//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;
import java.util.ArrayList;
import java.util.List;

public abstract class Game {
    protected Mark[][] gameBoard = new Mark[5][5];
    protected Mark turn = Mark.X;
    protected boolean gameOver = false;
    protected Mark winner = null;

    public Game() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                gameBoard[r][c] = Mark.EMPTY;
            }
        }
    }

    public Mark[][] getGameBoard() {
        return gameBoard;
    }

    public void setGameBoard(Mark[][] gameBoard) {
        this.gameBoard = gameBoard;
    }

    public Mark getTurn() {
        return turn;
    }

    public void setTurn(Mark turn) {
        this.turn = turn;
    }

    public List<Cell> getFreeCells() {
        List<Cell> free = new ArrayList<>();
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                if (gameBoard[r][c] == Mark.EMPTY) {
                    free.add(new Cell(r, c));
                }
            }
        }
        return free;
    }

    public void printBoard() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                char ch = gameBoard[r][c] == Mark.EMPTY ? '.' : (gameBoard[r][c] == Mark.X ? 'X' : 'O');
                System.out.print(ch + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}