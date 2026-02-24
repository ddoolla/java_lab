package pattern.observer.ex01;

/*
* Observer
*   - Subject의 상태가 변경될 때 호출되는 update() 메서드 정의
* */
public interface Observer {
    void update(String message);
}
