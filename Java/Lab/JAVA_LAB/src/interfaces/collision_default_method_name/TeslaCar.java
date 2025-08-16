package interfaces.collision_default_method_name;

public class TeslaCar implements ElectricCar{

  @Override
  public void drive() {
    System.out.println("Driving TeslaCar!");
  }
}
