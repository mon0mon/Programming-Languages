package concurrency.synchronized_keyword;

// 기반 클래스
class GoodBaseCache {
    private String cacheData;
    // 기반 클래스만의 비공개 락 객체
    private final Object baseLock = new Object();

    public void set(String data) {
        synchronized (baseLock) { // baseLock으로 동기화
            System.out.println("기반 클래스: 캐시 데이터 설정 시작...");
            try {
                Thread.sleep(2000);
                this.cacheData = data;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("기반 클래스: 캐시 데이터 설정 완료.");
        }
    }

    public String get() {
        synchronized (baseLock) {
            return this.cacheData;
        }
    }
}

// 하위 클래스
class GoodLoggingCache extends GoodBaseCache {
    private int logCount = 0;
    // 하위 클래스만의 비공개 락 객체
    private final Object loggingLock = new Object();

    public void logAccess() {
        synchronized (loggingLock) { // loggingLock으로 동기화
            System.out.println("하위 클래스: 로그 기록 시작...");
            this.logCount++;
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("하위 클래스: 로그 기록 완료. 총 접근 횟수: " + logCount);
        }
    }
}

// 실행 코드
public class PrivateLockExample {
    public static void main(String[] args) {
        GoodLoggingCache cache = new GoodLoggingCache();

        // 스레드 1: 캐시 데이터를 설정 (baseLock 사용)
        new Thread(() -> cache.set("중요한 데이터")).start();

        // 스레드 2: 캐시 접근 로그를 남김 (loggingLock 사용)
        new Thread(() -> cache.logAccess()).start();
    }
}
