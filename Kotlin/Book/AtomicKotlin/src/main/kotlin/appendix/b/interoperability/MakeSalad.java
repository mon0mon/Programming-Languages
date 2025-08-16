package appendix.b.interoperability;

import static atomictest.AtomicTestKt.eq;

//  appb13_MakeSalad
public class MakeSalad {

  public static void main(String[] args) {
    eq(Utils.salad(), "Lettuce!");
  }
}
