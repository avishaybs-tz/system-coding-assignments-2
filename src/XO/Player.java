//Matan Elhayani id:322856501
//avishai Benshushan id:207993437
package XO;

// מחלקה אבסטרקטית לשחקן המריץ מהלכים כתהליכון
public abstract class Player implements Runnable {
    protected Mark mark;
    protected Game game;

    public Player(Mark mark, Game game) {
        this.mark = mark;
        this.game = game;
    }

    public Mark getMark() {
        return mark;
    }

    public Game getGame() {
        return game;
    }
}
