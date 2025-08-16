import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class AutoCloseableExample2 {
    public static void main(String[] args) {
        Boolean inErrorState = true;

        try (CustomResource customResource = new CustomResource()) {
            customResource.doSomething();
            if (inErrorState) throw new IOException("TEST!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static class CustomResource implements AutoCloseable {
        private final FileInputStream fis;
        private final BufferedInputStream bis;

        public CustomResource() throws FileNotFoundException {
            this.fis = new FileInputStream("D:\\Study\\Language\\Java\\Feature\\AutoCloseable\\sample.txt");
            this.bis = new BufferedInputStream(fis);
        }

        public void doSomething() throws IOException {
            String inputStr = new String(bis.readAllBytes());
            System.out.println(inputStr);
        }

        @Override
        public void close() throws Exception {
            System.out.println("AutoCloseable Initiated!");
            System.out.println("FileInputStream and BufferedInputStream is now closed!");
            fis.close();
            bis.close();
        }
    }
}
