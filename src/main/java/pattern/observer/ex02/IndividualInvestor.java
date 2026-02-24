package pattern.observer.ex02;

// ConcreteObserver 1
public class IndividualInvestor implements StockObserver {

    private String name;

    public IndividualInvestor(String name) {
        this.name = name;
    }

    @Override
    public void onPriceChanged(String stockName, double oldPrice, double newPrice) {
        double changeRate = ((newPrice - oldPrice) / oldPrice) * 100;
        String arrow = newPrice > oldPrice ? "▲" : "▼";
        System.out.printf("[%s] %s %s %.1f%% 변동 알림 수신%n",
                name, stockName, arrow, Math.abs(changeRate));
    }
}
