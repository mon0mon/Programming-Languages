package concurrency_issue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <a href="https://www.jetbrains.com/help/idea/detect-concurrency-issues.html#problem">Detect Concurrency Issue</a>
 */
public class ConcurrencyTest {
    /**
     * 단순히 synchonizedList를 쓰는 것 만으로는 Race Condition을 해결할 수 없음
     * 문제는 list에 하나의 쓰레드만 사용하도록 보장하는 것이 아님
     *
     * addIfAbsent에서 여러 쓰레드가 동시에 read해서, guard 조건을 통과하는 것이 동시성 문제를 유발
     */
    static final List a = Collections.synchronizedList(new ArrayList());

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> addIfAbsent(17));
        t.start();
        addIfAbsent(17);
        t.join();
        System.out.println(a);
    }

    private static void addIfAbsent(int x) {
        if (!a.contains(x)) {
            a.add(x);
        }
    }
}
