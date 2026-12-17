package stocks;

import java.util.Random;

public class StockUpdateThread implements Runnable {
    private final StockServer server;
    private final Random random = new Random();

    public StockUpdateThread(StockServer server) {
        this.server = server;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            for (StockServer.Stock stock : StockServer.Stock.values()) {
                int newValue = 100 + random.nextInt(401);
                server.UpdateStock(stock, newValue);
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}