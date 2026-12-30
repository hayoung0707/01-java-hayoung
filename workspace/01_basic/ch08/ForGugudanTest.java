package ch08;

import java.util.Scanner;

// 입력받은 구구단 출력
public class ForGugudanTest {
    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//        int number;
//
//        System.out.print("구구단 몇단?:");
//        number = scanner.nextInt();
        int dan = Integer.parseInt(args[0]);

        for(int i = 1 ; i<= 9; i++ ){
            System.out.printf("%d * %d = %d\n",dan,i,dan*i);
        }

    }
}
