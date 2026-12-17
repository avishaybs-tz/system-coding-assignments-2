package Race;

public class Racer implements Runnable {
    private static int globalId = 1;
    private final int id;
    private int speed;
    private final Track track;

    public Racer(int speed, Track track) {
        synchronized (Racer.class) {
            this.id = globalId++;
        }
        if (speed < 1 || speed > 10) {
            System.out.println("Error: speed must be between 1 and 10.");
            this.speed = 1;
        } else {
            this.speed = speed;
        }
        this.track = track;
    }

    private String formatOrdinal(int place) {
        if (place == 1) {
            return "1st";
        }
        if (place == 2) {
            return "2nd";
        }
        if (place == 3) {
            return "3rd";
        }
        return place + "th";
    }

    public void go() {
        Thread.currentThread().setPriority(speed);

        for (int meter = 1; meter <= 100; meter++) {
            System.out.println("Runner " + id + " ran " + meter + " meters");
            if (meter == 100) {
                synchronized (track) {
                    track.finishedRacers++;
                    int place = track.finishedRacers;
                    System.out.println("Runner " + id + " finished " + formatOrdinal(place));
                }
            }
        }
    }

    @Override
    public void run() {
        go();
    }
}