package pattern.observer.ex01;

public class Main {
    public static void main(String[] args) {

        YoutubeChannel channel = new YoutubeChannel("코딩채널");

        Observer user1 = new Subscriber("Alice");
        Observer user2 = new Subscriber("Bob");
        Observer user3 = new Subscriber("Charlie");

        channel.subscribe(user1);
        channel.subscribe(user2);
        channel.subscribe(user3);

        channel.uploadVideo("옵저버 패턴 강의");

        System.out.println();
        channel.unsubscribe(user2);

        channel.uploadVideo("전략 패턴 강의");
    }
}
