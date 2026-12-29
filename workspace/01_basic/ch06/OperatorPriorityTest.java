package ch06;

public class OperatorPriorityTest {
    public static void main(String[] args){
        // 1. 산술 연산자 우선 순위, 사칙연산 같
        int result1 = 5 + 3 * 2 ;
        System.out.println("result1 : " + result1);

        // 괄호를 사용하믄 우선순위를 1순위로 지정 가능.
        int result2 = (5+3)*2;
        System.out.println("result2 : " + result2);

        // 2. 비교 연산자와 논리 연산자, 비교 연산자가 먼저
        boolean result3 = 10 > 5 && 3 < 1;
        System.out.println("result3 : " + result3);


    }
}
