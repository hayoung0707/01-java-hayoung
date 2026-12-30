package ch08;

import java.util.Scanner;

//카페 메뉴 주문
public class DoWhileTest {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int menu;

        do{
            System.out.println("==menu==");
            System.out.println("1.아메리카노");
            System.out.println("2.caferatte");
            System.out.println("0.종료");
            System.out.print("고르시오 : ");
            menu = scanner.nextInt();

            switch (menu){
                case 1 -> System.out.println("아메리카노");
                case 2 -> System.out.println("카페라떼");
                case 0 -> System.out.println("종료");
                default -> System.out.println("존재하지 않습니다. 디ㅅ..ㅣ 고.,르./.시오");
            }
            System.out.println();
        }while(menu != 0);
    }
}
