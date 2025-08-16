package appendix.b.interoperability;

import static atomictest.AtomicTestKt.eq;

import appendix.b.interop.Basic;

//  appb06_UsingKotlinClass
public class UsingKotlinClass {

  public static void main(String[] args) {
    Basic b = new Basic();
    eq(b.getProperty1(), 1);
    b.setProperty1(12);
    eq(b.value(), 120);
  }
}
