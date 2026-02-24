package pattern.observer.ex01;

/*
* ConcreteObserver
*   - 상태 변경 알림을 받아 동작하는 클래스
* */
public class Subscriber implements Observer {

    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + "님 알림 수신 -> " + message);
    }
}
