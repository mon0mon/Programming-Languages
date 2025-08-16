package concurrency_issue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Reproduces a concurrency issue where multiple threads attempt to add the same value to a synchronized list.
 */
public class ConcurrencyTest2 {
    static final List a = Collections.synchronizedList(new ArrayList());
    static final Random random = new Random();

    public static void main(String[] args) {
        while (true) {
            try {
                a.clear(); // 테스트 반복 시 리스트 초기화
                testConcurrency();
                System.out.println("테스트 성공: " + a);
            } catch (Exception e) {
                System.out.println("경쟁 상태 감지! 예외 발생:");
                e.printStackTrace();
                break; // 예외 발생 시 반복 중단
            }
        }
    }

    private static void testConcurrency() throws InterruptedException {
        final int THREAD_COUNT = 15; // 15개 스레드 사용
        final int VALUE_TO_ADD = random.nextInt(100); // 랜덤 값 생성

//        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);
//
//        // 여러 스레드에서 동시에 같은 값을 추가하도록 시도
//        for (int i = 0; i < THREAD_COUNT; i++) {
//            executor.submit(() -> {
//                addIfAbsent(VALUE_TO_ADD);
//            });
//        }
//        executor.shutdown();
//        checkCurrentState();

        try (ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT)) {
            // CountDownLatch를 사용하여 모든 스레드가 동시에 시작하도록 함
            CountDownLatch startLatch = new CountDownLatch(1);
            CountDownLatch endLatch = new CountDownLatch(THREAD_COUNT);

            for (int i = 0; i < THREAD_COUNT; i++) {
                executor.submit(() -> {
                    try {
                        startLatch.await(); // 모든 스레드가 이 지점에서 대기
                        addIfAbsent(VALUE_TO_ADD);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        endLatch.countDown();
                    }
                });
            }

            startLatch.countDown(); // 모든 스레드를 동시에 시작
            endLatch.await(); // 모든 스레드가 완료될 때까지 대기

            executor.shutdown();
            checkCurrentState();
        }
    }

    private static void addIfAbsent(int x) {
        if (!a.contains(x)) {
            a.add(x);
        }
    }

    private static void checkCurrentState() {
        if (a.size() > 1) {
            throw new RuntimeException("동시에 추가된 값이 있습니다: " + a);
        }
    }
}
