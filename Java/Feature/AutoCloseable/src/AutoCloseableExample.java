/**
 * <a href="https://almond0115.tistory.com/entry/AutoCloseable-%ED%81%B4%EB%9E%98%EC%8A%A4#4.%20AutoCloseable%20%EA%B5%AC%ED%98%84%20%ED%81%B4%EB%9E%98%EC%8A%A4%20%EB%A7%8C%EB%93%A4%EA%B8%B0-1">Link</a>
 */
public class AutoCloseableExample {
    public static void main(String[] args) {
        try (CustomResource customResource = new CustomResource()) {
            customResource.doSomething();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static class CustomResource implements AutoCloseable {
        public void doSomething() {
            System.out.println("Do Something...");
        }

        @Override
        public void close() throws Exception {
            System.out.println("CustomResource Closed!");
        }
    }
}
