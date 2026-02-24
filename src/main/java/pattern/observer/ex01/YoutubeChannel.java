package pattern.observer.ex01;

import java.util.ArrayList;
import java.util.List;

/*
* ConcreteSubject
*   - 실제 상태를 가지는 클래스
* */
public class YoutubeChannel implements Subject {

    private String channelName;
    private List<Observer> subscribers = new ArrayList<>();

    public YoutubeChannel(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void subscribe(Observer observer) {
        subscribers.add(observer);
        System.out.println("새 구독자가 [" + channelName + "] 채널을 구독했습니다.");
    }

    @Override
    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
        System.out.println("구독자가 [" + channelName + "] 채널 구독을 취고했습니다.");
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer subscriber : subscribers) {
            subscriber.update(message); // 상태 변경 시 호출
        }
    }

    public void uploadVideo(String videoTitle) {
        System.out.println("\n[" + channelName + "] 새 영상 업로드: " + videoTitle);
        notifyObservers("[" + channelName + "] 새 영상: " + videoTitle); // 상태 변경 시 알림
    }
}
