package appendix.b.interoperability;

import static atomictest.AtomicTestKt.eq;

import appendix.b.interop.Appb09_TopLevelFunctionKt;

//  appb10_CallTopLevelFunction
public class CallTopLevelFunction {

  public static void main(String[] args) {
    eq(Appb09_TopLevelFunctionKt.hi(), "Hello!");
  }
}
