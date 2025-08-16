package event_driven.sample_02;

import java.util.concurrent.Flow;

public class MySubscriber implements Flow.Subscriber<String> {
    private Flow.Subscription subscription;
    private final String name;

    public MySubscriber(String name) {
        this.name = name;
    }

    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        this.subscription = subscription;
        System.out.println("[" + name + "] 구독 시작");
        // 초깃값으로 한 번에 몇 개의 이벤트를 받을지 요청
        subscription.request(1);
    }

    @Override
    public void onNext(String item) {
        System.out.println("[" + name + "] 이벤트 수신: " + item);

        // 다음 이벤트를 계속 요청
        subscription.request(1);
    }

    @Override
    public void onError(Throwable throwable) {
        System.err.println("[" + name + "] 에러 발생: " + throwable.getMessage());
    }

    @Override
    public void onComplete() {
        System.out.println("[" + name + "] 모든 이벤트 수신 완료");
    }
}
