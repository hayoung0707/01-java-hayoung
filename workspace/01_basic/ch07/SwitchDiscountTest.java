package ch07;

/*
* 주석을 작성해
* 회원 등급에 따른 할인 혜택 적용
* A : gold, 50
* B : sliver, 30
* C : bronze, 10
* D : common, 0
* */
public class SwitchDiscountTest {
    public static void main(String[] args){
        int price = 10000;
        char grade = 'C';
        int discountRate = 0;
        int lastPrice = price;

        // if문 사용
        if(grade == 'A'){
            discountRate = 50;
        }else if(grade == 'B'){
            discountRate = 30;
        } else if (grade == 'C') {
            discountRate = 10;
        }
        //else 없어도 됨. 기본 할인율이 0이라 의미 없.

        // switch문 사용
        switch (grade){
            case 'A':
                discountRate = 50;
                break;
            case 'B':
                discountRate = 30;
                break;
            case 'C':
                discountRate = 10;
                break;
        }

        lastPrice =(int) (price * ( 1 -discountRate/100.0 ));

        System.out.printf("회원님은 %s등급이므로, 정상가 %d원에서 %d%% 할인된 가격 %d원 입니다.",
                grade,price,discountRate,lastPrice);
    }
}
