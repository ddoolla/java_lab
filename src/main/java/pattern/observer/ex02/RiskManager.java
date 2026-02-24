package pattern.observer.ex02;

// ConcreteObserver 3
public class RiskManager implements StockObserver {

    private double alertThreshold;

    public RiskManager(double alertThreshold) {
        this.alertThreshold = alertThreshold;
    }

    @Override
    public void onPriceChanged(String stockName, double oldPrice, double newPrice) {
        if (oldPrice == 0) return;
        double changeRate = Math.abs((newPrice - oldPrice) / oldPrice) * 100;
        if (changeRate >= alertThreshold) {
            System.out.printf("[리스크 경보] %s 급변동 감지! 변동룰: %.1f%% -> 거래 일시정지 검토%n",
                    stockName, changeRate);
        }
    }
}
