package concurrency.deadlock;

/**
 * 자바 트러블슈팅
 * 데드락
 * pg. 111
 *
 * @See <a href="https://docs.oracle.com/javase/tutorial/essential/concurrency/deadlock.html">Oracle Java Docs - Deadlock</a>
 */
public class Deadlock {
    record Friend(String name) {
        public synchronized void bow(Friend bower) {
            System.out.format("%s: %s has bowed to me!%n", this.name, bower.name());
            bower.bowBack(this);
        }

        public synchronized void bowBack(Friend bower) {
            System.out.format("%s: %s has bowed back to me!%n", this.name, bower.name());
        }
    }

    public static void main(String[] args) {
        var alphones = new Friend("Alphonse");
        var gaston = new Friend("Gaston");

        Thread thread = new Thread(() -> alphones.bow(gaston));
        thread.start();
        thread.stop();
        new Thread(() -> gaston.bow(alphones)).start();
    }
}
