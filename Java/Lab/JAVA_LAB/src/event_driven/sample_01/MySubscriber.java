package event_driven.sample_01;

import java.util.concurrent.Flow;

public class MySubscriber implements Flow.Subscriber<String> {

    private Flow.Subscription subscription;
    private final String subscriberName;

    public MySubscriber(String subscriberName) {
        this.subscriberName = subscriberName;
    }

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        this.subscription = subscription;
        // 구독 시작 시 1개 이상의 아이템을 요청해야 onNext가 호출됨
        subscription.request(1);
        System.out.println("[" + subscriberName + "] 구독 시작");
    }

    @Override
    public void onNext(String item) {
        System.out.println("[" + subscriberName + "] 이벤트 수신: " + item);

        // 다음 이벤트를 계속해서 받기 위해 요청
        subscription.request(1);
    }

    @Override
    public void onError(Throwable throwable) {
        System.err.println("[" + subscriberName + "] 에러 발생: " + throwable.getMessage());
    }

    @Override
    public void onComplete() {
        System.out.println("[" + subscriberName + "] 모든 이벤트 수신 완료");
    }
}
