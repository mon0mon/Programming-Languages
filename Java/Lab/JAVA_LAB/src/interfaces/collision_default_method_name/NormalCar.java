package interfaces.collision_default_method_name;

public class NormalCar implements GasolineCar{

  @Override
  public void drive() {
    System.out.println("Driving NormalCar!");
  }
}
