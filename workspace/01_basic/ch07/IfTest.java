package ch07;

public class IfTest {
    public static void main(String[] args){
        // 입력한 숫자가 3의 배수일 경우 -> 배수인 걸 출력
        // 3의 배수가 아닌 경우, "3의 배수가 아니다"출력
        // 3의 배수가 아니면 홀짝 여부 출력

        int num = 23;

//        if(num % 3 ==0){
//            System.out.println(num + " : 3의 배수입니다.");
//        }
//        if(num % 3 !=0){
//            System.out.println(num + " : 3의 배수가 아닙니다.");
//        }
//
//        if(num % 3 ==0){
//            System.out.println(num + " : 3의 배수입니다.");
//        }
//        else{
//            System.out.println(num + " : 3의 배수가 아닙니다.");
//        }

//        if(num % 3 == 0){ // 3의 배수임
//            System.out.println(num + " : 3의 배수입니다.");
//        }else{ // 3의 배수가 아님
//            if(num % 2 == 0){
//                System.out.println(num + " : 짝수입니다.");
//            }else{
//                System.out.println(num + " : 홀수입니다.");
//            }
//        }

        if(num % 3 ==0){ // 3의 배수임
            System.out.println(num + " : 3의 배수입니다.");
        }else if(num % 2 == 0){
            System.out.println(num + " : 짝수입니다.");
        }else{
            System.out.println(num + " : 홀수입니다.");
        }
    }
}