import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class TryWithResources {
    public static void main(String[] args) {
        Boolean inErrorState = true;

        /**
         * Try With Resources의 경우 선언된 변수는 try 문을 벗어나면 객체의 close 메소드 호출
         *
         * FileInputStream에서 close() 메소드의 Javadoc 일부
         * Overriding close to perform cleanup actions is reliable only when called directly or when called by try-with-resources.
         */
        try (
                FileInputStream is = new FileInputStream("D:\\Study\\Language\\Java\\Feature\\AutoCloseable\\sample.txt");
                BufferedInputStream bis = new BufferedInputStream(is);
        ) {
            if (inErrorState) throw new IOException("TEST!");
            String inputStr = new String(bis.readAllBytes());
            System.out.println(inputStr);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
