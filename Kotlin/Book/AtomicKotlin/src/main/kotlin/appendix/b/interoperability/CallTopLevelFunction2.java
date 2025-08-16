package appendix.b.interoperability;

import static appendix.b.interop.Appb09_TopLevelFunctionKt.*;
import static atomictest.AtomicTestKt.eq;

import appendix.b.interop.Appb09_TopLevelFunctionKt;

//  appb11_CallTopLevelFunction2
public class CallTopLevelFunction2 {

  public static void main(String[] args) {
    eq(hi(), "Hello!");
  }
}
