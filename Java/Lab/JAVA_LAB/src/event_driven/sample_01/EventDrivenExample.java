package event_driven.sample_01;

import java.util.concurrent.SubmissionPublisher;
import java.util.concurrent.TimeUnit;

public class EventDrivenExample {
    public static void main(String[] args) {
        // 1) 이벤트 발행자 생성
        try (SubmissionPublisher<String> publisher = new SubmissionPublisher<>()) {

            // 2) 구독자(Subscriber) 생성
            MySubscriber subscriberA = new MySubscriber("SubscriberA");
            MySubscriber subscriberB = new MySubscriber("SubscriberB");

            // 3) 발행자에 구독자 등록
            publisher.subscribe(subscriberA);
            publisher.subscribe(subscriberB);

            // 4) 이벤트(데이터) 발행
            for (int i = 1; i <= 5; i++) {
                String eventData = "이벤트 발생 #" + i;
                System.out.println("[Publisher] 이벤트 발행: " + eventData);

                // 발행: onNext()가 두 구독자에게 비동기로 호출됨
                publisher.submit(eventData);

                // 이벤트 간격 시뮬레이션
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("인터럽트 발생");
                }
            }

            // 모든 이벤트 발행 후 종료
            publisher.close();
        }

        // Publisher가 close()된 후에도 구독자가 모든 이벤트를 처리할 시간을 주기 위해 대기
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("메인 메서드 종료");
    }
}
