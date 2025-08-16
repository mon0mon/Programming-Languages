package generic.erasure;

public class er05_InnerType {
  public static class Internal<T> {}

  public static void main(String[] args) {
    Internal<String> internal = new Internal<String>(){
      public static void print() {
        System.out.println("internal");
      }
    };
    Class<?> classType = internal.getClass();

    System.out.println(classType + ", " + classType.getGenericSuperclass());
  }
}
