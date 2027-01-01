package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 이곳에 코드를 작성하세요.
        int number, count; //메뉴번호, 수량
        int price = 0; //주문 금액
        int discountRate = 0; //할인율
        int resultPrice = 0; //최종 가격
        int discountPrice = 0; //할인된 금액

        do {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료\n");
            System.out.print("메뉴 번호 입력: ");

            number = scanner.nextInt();
            if(number == 0) break; //0 입력시 즉시 종료
            if(number < 0 || number >3){ //예외 먼저 처리함
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            System.out.print("수량 입력: ");
            count = scanner.nextInt();
            if(count < 1 ){
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            switch (number){
                case 1:
                    price += 3000 * count;
                    break;
                case 2:
                    price += 3500 * count;
                    break;
                case 3:
                    price += 4000 * count;
                    break;
                default: price += 0; //혹시 모를 예외에 가격은 변동 없게
            }
        }while(number != 0);

        if(price >= 15000){ //15000원 이상 구매시 10% 할인 가격 구하기
            discountRate = 10;
            resultPrice = (int) (price*(1-discountRate/100.0));
            discountPrice = price - resultPrice;
        }

        System.out.println("총 주문 금액: " + price + "원");
        System.out.println("할인 금액: " + discountPrice + "원");
        System.out.println("최종 결제 금액: " + resultPrice + "원");
    }
}
