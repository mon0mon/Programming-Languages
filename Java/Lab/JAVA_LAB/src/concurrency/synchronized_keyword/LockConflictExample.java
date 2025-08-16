package concurrency.synchronized_keyword;

// 기반 클래스
class BaseCache {
    private String cacheData;

    // 'this'를 락으로 사용
    public synchronized void set(String data) {
        System.out.println("기반 클래스: 캐시 데이터 설정 시작...");
        try {
            Thread.sleep(2000); // 작업 시뮬레이션
            this.cacheData = data;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("기반 클래스: 캐시 데이터 설정 완료.");
    }

    public synchronized String get() {
        return this.cacheData;
    }
}

// 하위 클래스
class LoggingCache extends BaseCache {
    private int logCount = 0;

    // 여기도 'this'를 락으로 사용
    public synchronized void logAccess() {
        System.out.println("하위 클래스: 로그 기록 시작...");
        this.logCount++;
        try {
            Thread.sleep(2000); // 로깅 작업 시뮬레이션
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("하위 클래스: 로그 기록 완료. 총 접근 횟수: " + logCount);
    }
}

// 실행 코드
public class LockConflictExample {
    public static void main(String[] args) {
        LoggingCache cache = new LoggingCache();

        // 스레드 1: 캐시 데이터를 설정 (기반 클래스의 메소드 호출)
        new Thread(() -> cache.set("중요한 데이터")).start();

        // 스레드 2: 캐시 접근 로그를 남김 (하위 클래스의 메소드 호출)
        new Thread(() -> cache.logAccess()).start();
    }
}
