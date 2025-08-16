package concurrency_issue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <a href="https://www.jetbrains.com/help/idea/detect-concurrency-issues.html#correct">Detect Concurrency Issue</a>
 */
public class ConcurrencyFixed {
    static final List a = Collections.synchronizedList(new ArrayList());

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> addIfAbsent(17));
        t.start();
        addIfAbsent(17);
        t.join();
        System.out.println(a);
    }

    private static void addIfAbsent(int x) {
        synchronized (a) {
            if (!a.contains(x)) {
                a.add(x);
            }
        }
    }
}
