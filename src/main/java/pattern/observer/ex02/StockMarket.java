package pattern.observer.ex02;

// Subject
public interface StockMarket {
    void addObserver(String stockName, StockObserver observer);
    void removeObserver(String stockName, StockObserver observer);
    void notifyObservers(String stockName, double oldPrice, double newPrice);
}
