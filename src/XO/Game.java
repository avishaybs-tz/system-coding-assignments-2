//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

import java.util.ArrayList;
import java.util.List;

// מחלקה אבסטרקטית המנהלת לוח 5x5, תורים, בדיקת ניצחון ב-4 רצופים והדפסת מצב המשחק
public abstract class Game {
    protected Mark[][] gameBoard;
    protected Mark turn;
    protected boolean gameOver;
    protected Mark winner;

    // מאתחלת לוח 5x5 ריק ותור ראשון של X
    public Game() {
        this.gameBoard = new Mark[5][5];
        this.turn = Mark.X;
        this.gameOver = false;
        this.winner = null;
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                this.gameBoard[r][c] = Mark.EMPTY;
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

    // מחזירה רשימה של כל התאים הפנויים בלוח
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

    // בודקת אם לא נותרו תאים פנויים בלוח
    public synchronized boolean isBoardFull() {
        return getFreeCells().isEmpty();
    }

    // מבצעת מהלך בטוח מבחינת תהליכונים, בודק ניצחון או לוח מלא ומחליף תור
    public synchronized boolean makeMove(int row, int col, Mark mark) {
        if (gameOver) {
            return false;
        }
        if (isBoardFull()) {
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
        if (isBoardFull()) {
            System.out.println("Board is full");
            gameOver = true;
            return true;
        }
        turn = (turn == Mark.X) ? Mark.O : Mark.X;
        return true;
    }

    // בודק רצף של 4 סימנים זהים בשורה, בעמודה או באלכסון
    public boolean checkWin(Mark mark) {
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                for (int[] dir : directions) {
                    int count = 0;
                    for (int step = 0; step < 4; step++) {
                        int nr = r + dir[0] * step;
                        int nc = c + dir[1] * step;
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

    // מדפיס את הלוח הנוכחי של המשחק
    public synchronized void printBoard() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                char symbol = '.';
                if (gameBoard[r][c] == Mark.X) {
                    symbol = 'X';
                } else if (gameBoard[r][c] == Mark.O) {
                    symbol = 'O';
                }
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public abstract void startGame();
}

