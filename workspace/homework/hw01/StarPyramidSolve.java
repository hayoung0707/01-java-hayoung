package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        int height; //층수

        do{
            System.out.print("피라미드 층수 입력 (1~10): ");
            height = scanner.nextInt();
            if(height > 10 || height <= 0){
                System.out.println("1~10 사이의 숫자를 입력해주세요.");
            }
        }while (height > 10 || height <= 0);

        for(int i = 1; i <= height;i++){ //i가 0부터 시작이면 2*i-1 가 -1로 시작되므로 첫째 줄에 *출력 불가.
            for(int j = 0; j < height - i;j++){
                System.out.print(" ");
            }
            for(int k = 0; k < 2 * i - 1;k++){ //*만 찍을 것임 홀수개만 찍히면 됨
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
