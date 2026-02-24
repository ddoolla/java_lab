package pattern.observer.ex02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// ConcreteSubject
public class StockMarketImpl implements StockMarket {

    // 종목별 구독자 관리
    private Map<String, List<StockObserver>> observerMap = new HashMap<>();
    // 종목별 현재 가격
    private Map<String, Double> stockPrices = new HashMap<>();

    @Override
    public void addObserver(String stockName, StockObserver observer) {
        observerMap.computeIfAbsent(stockName, k -> new ArrayList<>()).add(observer);
    }

    @Override
    public void removeObserver(String stockName, StockObserver observer) {
        List<StockObserver> observers = observerMap.get(stockName);
        if (observers != null) observers.remove(observer);
    }

    @Override
    public void notifyObservers(String stockName, double oldPrice, double newPrice) {
        List<StockObserver> observers = observerMap.getOrDefault(stockName, new ArrayList<>());
        for (StockObserver observer : observers) {
            observer.onPriceChanged(stockName, oldPrice, newPrice);
        }
    }

    // 가격 업데이트
    public void setPrice(String stockName, double newPrice) {
        double oldPrice = stockPrices.getOrDefault(stockName, 0.0);
        stockPrices.put(stockName, newPrice);

        System.out.printf("%n📈 [%s] 가격 변동: %.0f원 → %.0f원%n", stockName, oldPrice, newPrice);
        notifyObservers(stockName, oldPrice, newPrice); // 가격 업데이트 시 구독자 알림
    }

    public double getPrice(String stockName) {
        return stockPrices.getOrDefault(stockName, 0.0);
    }
}
