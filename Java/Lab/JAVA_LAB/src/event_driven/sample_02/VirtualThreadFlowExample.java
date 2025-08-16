package event_driven.sample_02;

import java.util.concurrent.*;

public class VirtualThreadFlowExample {

    private VirtualThreadFlowExample() {
    }

    public static void main(String[] args) {
        // 1. Virtual Thread 기반 ExecutorService 생성
        ExecutorService vThreadExecutor =
                Executors.newThreadPerTaskExecutor(Thread.ofVirtual().factory());

        // 2. SubmissionPublisher 생성 시 Executor 주입
        try (SubmissionPublisher<String> publisher =
                     new SubmissionPublisher<>(vThreadExecutor, Flow.defaultBufferSize())) {

            // 3. 구독자 등록
            MySubscriber subscriberA = new MySubscriber("SubscriberA");
            MySubscriber subscriberB = new MySubscriber("SubscriberB");
            publisher.subscribe(subscriberA);
            publisher.subscribe(subscriberB);

            // 4. 이벤트 발행 (비동기로 구독자에게 전달됨)
            for (int i = 1; i <= 5; i++) {
                String event = "Event #" + i;
                System.out.println("[Publisher] 발행: " + event);
                publisher.submit(event);

                // 이벤트 간 시간차 시뮬레이션
                try {
                    TimeUnit.MILLISECONDS.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("인터럽트 발생");
                }
            }

            // 모든 이벤트 발행 후 Publisher 종료
            publisher.close();
        }

        // 구독자가 이벤트를 처리할 시간을 주기 위해 잠시 대기
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 5. Virtual Thread Executor 종료
        vThreadExecutor.shutdown();
        System.out.println("메인 메서드 종료");
    }
}
