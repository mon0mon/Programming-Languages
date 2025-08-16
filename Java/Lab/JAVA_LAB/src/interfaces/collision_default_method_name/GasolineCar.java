package interfaces.collision_default_method_name;

public interface GasolineCar {
  void drive();

  default void fillUp() {
    System.out.println("Fill up Gasoline!");
  }
}
