package hw01;

import java.util.Scanner;

// [문제 3] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        int answer = (int) (Math.random() * 50) + 1; //정답 설정
        int number;//사용자가 입력한 정답
        int count = 0; //시도 횟수

        System.out.print("1~50 사이 숫자 입력: ");
        number = scanner.nextInt();

        if(number == answer){
            count++;
        }
        while(number != answer){
            if(number > 50){
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                System.out.print("1~50 사이 숫자 입력: ");
                number = scanner.nextInt();
                continue;
            }
            if(number > answer){ //정수만 입력된다면, number는 answer보다 크거나 작은 경우 2가지 뿐일 것이다.
                System.out.println("DOWN"); //number와 answer가 같다면 while 빠져나가니까.
            }
            else{
                System.out.println("UP");
            }
            count++;
            System.out.print("1~50 사이 숫자 입력: ");
            number = scanner.nextInt();
        }
        System.out.println("정답입니다! " + count + "번 만에 맞혔습니다.");
    }
}
