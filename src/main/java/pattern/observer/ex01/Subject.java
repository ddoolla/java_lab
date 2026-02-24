package pattern.observer.ex01;

/*
* Subject
*   - Observer를 등록, 제거하는 기능 제공
*   - 상태 변경 시 Observer들에게 알림
* */
public interface Subject {
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservers(String message);
}
