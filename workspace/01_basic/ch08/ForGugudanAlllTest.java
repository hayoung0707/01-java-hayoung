package ch08;

// 2~9단 출력하기
public class ForGugudanAlllTest {
    public static void main(String[] args){
        for(int i = 1; i<= 9; i++){ //1~9행
            for(int k = 2; k<=9;k++){ //2~9단
                System.out.printf("%d * %d = %d\t",k,i,i*k);
            }
            System.out.println();
        }
    }
}
