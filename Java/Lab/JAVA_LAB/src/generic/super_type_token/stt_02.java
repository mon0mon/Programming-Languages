package generic.super_type_token;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/**
 * @see <a href="https://ka0oll.tistory.com/6">Blog</a>
 */
public class stt_02 {
  static abstract class TypeReference<T> {

    private Type type;

    protected TypeReference() {
      Type superClassType = getClass().getGenericSuperclass();
      if (!(superClassType instanceof ParameterizedType)) {  // sanity check
        throw new IllegalArgumentException("TypeReference는 항상 실제 타입 파라미터 정보와 함께 생성되어야 합니다.");
      }
      this.type = ((ParameterizedType)superClassType).getActualTypeArguments()[0];
    }

    public Type getType() {
      return type;
    }

  }

  public static void main(String[] args){
    TypeReference<List<String>> ref = new TypeReference<List<String>>(){};//상속받는다
    //바로위의 상위 타입에 대한 제네릭 타입은 존재한다.
    Type type = ref.getType(); // List<String>.class의 타입정보이다.
  }
}
