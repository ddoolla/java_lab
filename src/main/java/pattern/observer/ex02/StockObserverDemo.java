package pattern.observer.ex02;

public class StockObserverDemo {
    public static void main(String[] args) {

        StockMarketImpl market = new StockMarketImpl();

        market.setPrice("삼성전자", 70000);
        market.setPrice("카카오", 50000);

        IndividualInvestor alice = new IndividualInvestor("Alice");
        IndividualInvestor bob = new IndividualInvestor("Bob");
        TradingBot bot = new TradingBot("Alpha-Bot", 62000, 70000);
        RiskManager riskManager = new RiskManager(5.0);

        market.addObserver("삼성전자", alice);
        market.addObserver("삼성전자", bot);
        market.addObserver("삼성전자", riskManager);
        market.addObserver("카카오", bob);
        market.addObserver("카카오", riskManager);

        System.out.println("\n===== 장 시작 =====");
        market.setPrice("삼성전자", 73000);
        market.setPrice("삼성전자", 61000);
        market.setPrice("카카오", 47000);
        market.setPrice("삼성전자", 79000);

        System.out.println("\n====== Bob 카카오 구독 취소 ======");
        market.removeObserver("카카오", bob);
        market.setPrice("카카오", 45000);
    }
}
