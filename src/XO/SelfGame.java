//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

// משחק אוטומטי מלא בין שני תהליכוני שחקן עצמאיים
public class SelfGame extends Game {
    @Override
    public void startGame() {
        Player playerX = new SelfPlayer(Mark.X, this);
        Player playerO = new SelfPlayer(Mark.O, this);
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
