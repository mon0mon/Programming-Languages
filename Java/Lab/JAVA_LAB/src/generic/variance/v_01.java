package generic.variance;

import java.util.ArrayList;
import java.util.List;

public class v_01 {

  public static void main(String[] args) {
    // Java
    List<String> strs = new ArrayList<String>();

    // Required type:
    //   List <Object>
    // Provided:
    //   List <String>
// Java reports a type mismatch here at compile-time.
//    List<Object> objs = strs;
//
//// What if it didn't?
//// We would be able to put an Integer into a list of Strings.
//    objs.add(1);
//
//// And then at runtime, Java would throw
//// a ClassCastException: Integer cannot be cast to String
//    String s = strs.get(0);
  }
}
