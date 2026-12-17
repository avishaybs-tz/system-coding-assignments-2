import stocks.StockServer;
import stocks.StockUpdateThread;
import stocks.StockWatcher;

public static void main(String[] args) {
    StockServer server = new StockServer();

    Thread updateThread = new Thread(new StockUpdateThread(server));
    Thread tamiThread = new Thread(new StockWatcher("Tami Tan", StockServer.Stock.MICROSOFT, "Microsoft Stock", server));
    Thread timThread = new Thread(new StockWatcher("Tim Sroli", StockServer.Stock.APPLE, "Apple Stock", server));
    Thread simaThread = new Thread(new StockWatcher("Sima Dids", StockServer.Stock.GOOGLE, "Google Stock", server));

    updateThread.start();
    tamiThread.start();
    timThread.start();
    simaThread.start();

    try {
        updateThread.join();
        tamiThread.join();
        timThread.join();
        simaThread.join();
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}