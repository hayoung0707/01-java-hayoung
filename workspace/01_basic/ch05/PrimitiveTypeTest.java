package ch05; // 폴더 정보

public class PrimitiveTypeTest { // class
    public static void main(String[] args){ // main method, java 프로그램 시작점
        // 실행코드 작업
        int age; // 이건 주석이다. 1. 변수 선언
        age = 25; // 2. 변수의 값을 할당할 것.
        System.out.println(age); //콘솔에 출력
        age = 30;// 변수의 값을 재할당
        System.out.println(age);

        int score = 100; // 변수 선언과 동시에 값 할당
        System.out.println(score);

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 1000000000;
        System.out.println(num);

        long bigNum = 10000000000L;
        System.out.println(bigNum);

        double pi = 3.1415926535;
        System.out.println(pi);
        // radius = 5, 넓이는?
        System.out.println(pi * 5 * 5);
        // radius = 4, 넓이는?
        System.out.println(pi * 4 * 4);

        float shotPi = 3.14f;
        System.out.println(shotPi);

        boolean isGood = true;
        System.out.println(isGood);

        boolean isMan = false;
        System.out.println(isMan);

        char grade = 'A';
        System.out.println(grade);

        // 문자열 : 2글자 이상의 문자들을 저장
        // String 타입의 변수로 선언, "" 필요
        String firstName = "멋쟁이";
        String lastName = "tomato";
        System.out.println(firstName + " " + lastName); // + : 결합연산자

        //final 변수 선언
        final double PI = 3.1415926535;
        System.out.println(PI * 5 * 5);
        //상수는 재할당 불가.
//         PI = 3.14;
        System.out.println(PI * 4 * 4);
    }
}
