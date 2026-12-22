/*

 * JVM의 주요 메모리 영역
 - 메서드 영역 : 클래스 정보, static 변수 (클래스가 로딩될 때 생성)
 - 스택 영역 : 지역변수, 매개변수 (함수가 호출될 때 생성, 함수가 끝나면 제거)
 - 힙 영역 : 객체, 배열 (new 등으로 생성, 더 이상 참조되지 않으면 GC가 정리)

 * 변수 : 값을 저장할 수 있는 메모리상의 공간
 age 공간 20값 -> 주소
 변수 타입 : 변수에 저장될 값이 어떤 타입인지를 저장하는 것
 변수 이름 : 변수에 붙인 이름
 변수 초기화 : 변수를 사용하기 전에 처음으로 값을 저장하는 것

 * 변수의 명명 규칙
 1. 대소문자가 구분되며 길이에 제한이 없다.
 2. 예약어를 사용해서는 안 된다. ex) static, main, int, ...
 3. 숫자로 시작하면 안 된다.
 4. 특수문 '_', '$'만을 허용한다.

 * 변수의 타입
 자료형은 크게 '기본형'과 '참조형' 두 가지로 나눌 수 있다.
 기본형 변수는 실제 값(data)을 저장하는 반면
 참조형 변수는 어떤 값이 저장되어 있는 주소를 값으로 갖는다.

 ** 기본형 : 논리형(boolean), 문자형(char), 정수형(byte, short, int, long), 실수형(float, double)
 - 논리형 : boolean
 true와 false 중 하나를 값으로 가지며, 조건식과 논리적 계산에 사용된

 ** 참조형 : 객체의 주소를 저장한다. 기본형을 제외한 나머지 타입(String, new, ...)

 */

public class B_variable_method {
    /*
     * 함수 : 프로그래밍에서 특정 작업을 수행하기 위한 코드의 묶음
     1. 함수 선언 : 함수의 이름과 특성을 정의하는 부분
     2. 매개 변수(파라미터) : 매개변수는 함수가 작업을 수행하는 데 필요한 입력값을 전달받는 부분
     3. 반환 타입 : 함수가 어떤 값을 반환할지를 정의하는 부분
     */
    public static void exam1()
    {
        // 수행할 내용
        byte myByte = 127;
        System.out.println("myByte : " + myByte);

        short myShort = 32767;
        System.out.println("myShort : " + myShort);

        int age = 20;
        System.out.println("age : " + age);

        int num1 = 100;
        System.out.println("num1 : " + num1);
        num1 = 200;
        System.out.println("num1 : " + num1);
        num1 = 200 + 300;
        System.out.println("num1 : " + num1);

        long myLong = 1234567890123456789L;
        System.out.println("myLong : " + myLong);

        char myChar = 'a';
        System.out.println("myChar : " + myChar);
        myChar = 65;
        System.out.println("myChar : " + myChar);

        boolean myBoolean = true;
        System.out.println("myBoolean : " + myBoolean);
        myBoolean = false;
        System.out.println("myBoolean : " + myBoolean);

        final float PI = 3.14f;
        System.out.println("PI : " + PI);
        final double D_PI = 3.1415926535;
        System.out.println("D_PI : " + D_PI);

        String str = "Hello World!";
        System.out.println("str : " + str);


    }

    static void main(String[] args) {
        // 함수 호출
        exam1();
    }
}
