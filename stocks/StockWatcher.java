package stocks;
import java.util.Random;

 public class StockWatcher implements Runnable {
    private final String name;
    private final StockServer.Stock stockType;
    private final String stockLabel;
    private final StockServer server;
    private final Random random = new Random();

    public StockWatcher(String name, StockServer.Stock stockType, String stockLabel, StockServer server) {
        this.name = name;
        this.stockType = stockType;
        this.stockLabel = stockLabel;
        this.server = server;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            int value = server.GetStock(stockType);
            System.out.println("Name: " + name + ", " + stockLabel + ": " + value + " USD");
            try {
                int sleepMillis = 1000 + random.nextInt(2001);
                Thread.sleep(sleepMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}

