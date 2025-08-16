#include <stdio.h>
#include <stdlib.h> // malloc, free 함수를 사용하기 위해 필요

// Java의 Person 클래스와 유사한 구조체 정의
typedef struct {
    char* name;
} Person;

// 시나리오 1: 포인터가 가리키는 구조체의 내용을 변경하는 함수
// Java의 첫 번째 예시와 결과적으로는 비슷해 보임
void changeName(Person* person_ptr) {
    printf("  (changeName) 받은 주소값: %p\n", person_ptr);
    person_ptr->name = "전우치"; // person_ptr이 가리키는 구조체의 name 멤버를 변경
}

// 시나리오 2: 원본 포인터 변수 자체를 변경하는 함수 (Java에서는 불가능)
// ** 이중 포인터(Person**)를 사용 **
void tryToChangeReference(Person** person_ptr_addr) {
    printf("  (tryToChangeReference) 받은 '포인터의 주소': %p\n", person_ptr_addr);
    printf("  (tryToChangeReference) 원본 포인터가 가리키던 주소: %p\n", *person_ptr_addr);

    // 새로운 Person을 위한 메모리 할당
    Person* newPerson = (Person*)malloc(sizeof(Person));
    newPerson->name = "임꺽정";
    printf("  (tryToChangeReference) 새로 할당된 객체의 주소: %p\n", newPerson);

    // 이제 원본 포인터가 새로운 객체를 가리키도록 변경
    // person_ptr_addr이 가리키는 곳(*person_ptr_addr)은 main의 originalPerson이므로
    // 그 값을 newPerson의 주소로 덮어씀
    *person_ptr_addr = newPerson;
}

int main() {
    // --- 시나리오 1 실행 ---
    printf("--- 시나리오 1: 객체 내용 변경 ---\n");
    Person* person1 = (Person*)malloc(sizeof(Person));
    person1->name = "홍길동";

    printf("메소드 호출 전 주소값: %p, 이름: %s\n", person1, person1->name);
    changeName(person1); // person1 포인터 변수의 '값(주소)'을 넘김
    printf("메소드 호출 후 주소값: %p, 이름: %s\n\n", person1, person1->name);


    // --- 시나리오 2 실행 ---
    printf("--- 시나리오 2: 참조 대상 자체 변경 ---\n");
    Person* person2 = (Person*)malloc(sizeof(Person));
    person2->name = "홍길동";

    printf("메소드 호출 전 주소값: %p, 이름: %s\n", person2, person2->name);
    // person2 포인터 '변수 자체의 주소(&person2)'를 넘김
    tryToChangeReference(&person2);
    printf("메소드 호출 후 주소값: %p, 이름: %s\n", person2, person2->name);

    // 동적 할당된 메모리 해제
    free(person1);
    free(person2);

    return 0;
}