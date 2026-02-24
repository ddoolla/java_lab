package pattern.observer.ex02;

// ConcreteObserver 2
public class TradingBot implements StockObserver {

    private String botName;
    private double buyThreshold;
    private double sellThreshold;

    public TradingBot(String botName, double buyThreshold, double sellThreshold) {
        this.botName = botName;
        this.buyThreshold = buyThreshold;
        this.sellThreshold = sellThreshold;
    }

    @Override
    public void onPriceChanged(String stockName, double oldPrice, double newPrice) {
        if (newPrice <= buyThreshold) {
            System.out.printf("[%s] %s %.0f원 -> 자동 매수 실행!%n", botName, stockName, newPrice);
        } else if (newPrice >= sellThreshold) {
            System.out.printf("[%s] %s %.0f원 -> 자동 매도 실행!%n", botName, stockName, newPrice);
        } else {
            System.out.printf("[%s] %s %.0f원 -> 관망%n", botName, stockName, newPrice);
        }
    }
}
