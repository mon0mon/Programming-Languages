package interfaces.collision_default_method_name;

//public class HybridCar implements ElectricCar, ElectricCar{
public class HybridCar implements ElectricCar{

  @Override
  public void drive() {
    System.out.println("Driving Car!");
  }
}
