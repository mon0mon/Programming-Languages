package hash_collision;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * @see <a href="https://inpa.tistory.com/entry/JAVA-☕-객체의-hashCode는-고유하지-않다-❌?category=976278">Blog</a>
 */
public class HashCollision_02 {

  public static void main(String[] args) {
    Set<Integer> set = new HashSet<>();
    int j = 1;

    // int형 범위(21억번) 돌림
    for (long i = Integer.MIN_VALUE; i < Integer.MAX_VALUE + 1L; i++) {
      Object obj = new Object(); // 객체 생성
      int hashCode = obj.hashCode(); // 해시코드 얻기

      // Map에 해당 해시 코드가 존재하는지 확인 (만일 있다면 출력)
      if (set.contains(obj.hashCode())) {
        System.out.println("해쉬 충돌 횟수 : " + j);
        System.out.println((i - Integer.MIN_VALUE + 1L) + "번째 루프");
        System.out.println("중복된 해시코드 : " + obj.hashCode());
        System.out.println("");

//        if (j >= 4) {
//          return; // 4번만 출력
//        }
        j++;
      } else {
        set.add(hashCode); // Map에 해시코드와 객체 등록
      }
    }
  }
}
