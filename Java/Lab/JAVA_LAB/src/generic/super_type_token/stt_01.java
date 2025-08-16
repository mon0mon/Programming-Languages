package generic.super_type_token;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;

/**
 * @see <a href="https://www.baeldung.com/java-super-type-tokens">Baeldung</a>
 */
public class stt_01 {

  static class ObjectMapper {

    public <T> T readValue(byte[] data, Class<T> clazz) {
      return null;
    }
  }

abstract static class TypeReference<T> {

    private final Type type;

    public TypeReference() {
      Type superclass = getClass().getGenericSuperclass();
      type = ((ParameterizedType) superclass).getActualTypeArguments()[0];
    }

    public Type getType() {
      return type;
    }
  }

  public static void main(String[] args) {
    ObjectMapper objectMapper = new ObjectMapper();
    byte[] data = null; // fetch json from somewhere

    //  String.class type information stayed during the runtime (reified)
    String json = objectMapper.readValue(data, String.class);

    //  Map<String, String>.class type information not stayed during runtime
    //  type information erasured during compilation
    //  https://docs.oracle.com/javase/tutorial/java/generics/erasure.html
    //    Map<String, String> type is not reified type, so it erasured during compliation
    //  Cannot access class object of parameterized type
//    Map<String, String> json2 = objectMapper.readValue(data, Map<String, String>.class); // won't compile

    TypeReference<Map<String, Integer>> token = new TypeReference<Map<String, Integer>>() {
    };
    String typeInfo = "java.util.Map<java.lang.String, java.lang.Integer>";
    Type type = token.getType();
    System.out.println(
        "type.getTypeName().equals(java.util.Map<java.lang.String, java.lang.Integer>) : "
            + type.getTypeName().equals(typeInfo));

    String typeStr = "java.lang.String";
    String typeInt = "java.lang.Integer";
    Type[] typeArguments = ((ParameterizedType) type).getActualTypeArguments();
    String[] typeArgs = new String[]{typeStr, typeInt};
    System.out.println("typeArguments[0].equals(" + typeStr + ") : " + typeArgs[0].equals(typeStr));
    System.out.println("typeArguments[1].equals(" + typeInt + ") : " + typeArgs[1].equals(typeInt));
  }
}
