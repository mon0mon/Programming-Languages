package interfaces.collision_default_method_name;

public interface ElectricCar {
  void drive();

  default void fillUp() {
    System.out.println("Charging Electricity!");
  }
}
