import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class TryCatchFinally {
    public static void main(String[] args) {
        FileInputStream fis = null;
        BufferedInputStream bis = null;
        Boolean inErrorState = true;

        try {
            fis = new FileInputStream("D:\\Study\\Language\\Java\\Feature\\AutoCloseable\\sample.txt");
            bis = new BufferedInputStream(fis);

            String inputStr = new String(bis.readAllBytes());
            if (inErrorState) throw new IOException("TEST!");
            System.out.println(inputStr);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (fis != null) {
                    if (inErrorState) throw new IOException("Exception While Closing FileInputStream!");
                    fis.close();
                    System.out.println("FileInputStream is closed!");
                }

                if (bis != null) {
                    if (inErrorState) throw new IOException("Exception While Closing BufferedInputStream!");
                    bis.close();
                    System.out.println("BufferedInputStream is closed!");
                }

            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("Close Error!\nAbort Closing");
            }
        }
    }
}
