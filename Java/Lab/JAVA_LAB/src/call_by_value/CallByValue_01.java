package call_by_value;

// C Language Call by Reference
// https://gist.github.com/mon0mon/d3ab567a1e58da4ecad50d05fbcb28cb
public class CallByValue_01 {
    public static void main(String[] args) {
        Person originalPerson = new Person("홍길동");
        System.out.println("메소드 호출 전 주소값: " + originalPerson);
        System.out.println("메소드 호출 전 이름: " + originalPerson.name);

        tryToChangeReference(originalPerson);

        System.out.println("메소드 호출 후 주소값: " + originalPerson); // 호출 전과 주소값 동일
        System.out.println("메소드 호출 후 이름: " + originalPerson.name); // "홍길동" 그대로!
    }

    public static void tryToChangeReference(Person personParameter) {
        // 'originalPerson'이 가리키는 주소값의 복사본이 'personParameter'에 전달됨
        System.out.println("메소드 내, 변경 전 주소값: " + personParameter);

        // 'personParameter'라는 "복사된 주소값 변수"에 새로운 객체의 주소를 할당
        personParameter = new Person("임꺽정");
        System.out.println("메소드 내, 변경 후 주소값: " + personParameter); // 새로운 주소값

        // 이 변경은 'personParameter'라는 지역 변수에만 영향을 미칠 뿐,
        // main 메소드의 'originalPerson' 변수에는 아무런 영향을 주지 못함
    }
}

class Person {
    String name;
    public Person(String name) {
        this.name = name;
    }
}
