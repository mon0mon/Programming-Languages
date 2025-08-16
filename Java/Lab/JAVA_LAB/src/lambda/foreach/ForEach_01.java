package lambda.foreach;

import java.util.stream.IntStream;

public class ForEach_01 {

  public static void main(String[] args) {
    StringBuilder sb = new StringBuilder();
    IntStream stream = IntStream.of('a', 'b', 'c', 'd', 'e', 'f');
    stream.mapToObj(num -> (char)num).forEach(sb::append);
    System.out.println("sb : " + sb.toString());
  }
}
