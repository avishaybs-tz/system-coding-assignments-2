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

    public synchronized Mark getTurn() {
        return turn;
    }

    public synchronized void setTurn(Mark turn) {
        this.turn = turn;
    }

    public synchronized boolean isGameOver() {
        return gameOver;
    }

    public synchronized Mark getWinner() {
        return winner;
    }

    public synchronized List<Cell> getFreeCells() {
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

    public synchronized boolean isBoardFull() {
        return getFreeCells().isEmpty();
    }

    public synchronized boolean makeMove(int row, int col, Mark mark) {
        if (gameOver) {
            return false;
        }
        if (getFreeCells().isEmpty()) {
            System.out.println("Board is full");
            gameOver = true;
            return false;
        }
        if (row < 0 || row >= 5 || col < 0 || col >= 5 || gameBoard[row][col] != Mark.EMPTY) {
            return false;
        }
        gameBoard[row][col] = mark;
        printBoard();
        if (checkWin(mark)) {
            winner = mark;
            gameOver = true;
            System.out.println("Player " + mark + " wins!");
            return true;
        }
        if (getFreeCells().isEmpty()) {
            System.out.println("Board is full");
            gameOver = true;
            return true;
        }
        turn = (turn == Mark.X) ? Mark.O : Mark.X;
        return true;
    }

    public boolean checkWin(Mark mark) {
        int[][] dirs = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                for (int[] d : dirs) {
                    int count = 0;
                    for (int k = 0; k < 4; k++) {
                        int nr = r + d[0] * k;
                        int nc = c + d[1] * k;
                        if (nr >= 0 && nr < 5 && nc >= 0 && nc < 5 && gameBoard[nr][nc] == mark) {
                            count++;
                        } else {
                            break;
                        }
                    }
                    if (count == 4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public synchronized void printBoard() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                char ch = gameBoard[r][c] == Mark.EMPTY ? '.' : (gameBoard[r][c] == Mark.X ? 'X' : 'O');
                System.out.print(ch + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public abstract void startGame();
}

