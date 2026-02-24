package pattern.observer.ex02;

// Observer
public interface StockObserver {
    void onPriceChanged(String stockName, double oldPrice, double newPrice);
}
