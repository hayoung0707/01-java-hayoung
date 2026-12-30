package ch08;

// 1부터 5까지의 합게를 구하시오.
public class WhileTest {
    public static void main(String[] args){
        int num = 5; //마지막 수
        int i = 1; //시작

        int sum = 0; //합계
        /*
        sum = sum + i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++;
        sum = sum + i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++;

        sum = sum + i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++;
        sum = sum + i;
        System.out.println("i: " + i + ", sum: " + sum);
        i++;
        sum = sum + i;
        System.out.println("i: " + i + ", sum: " + sum);
*/

        while(i <= num){
            sum += i;
            System.out.println(i + "부터" + num + "까지의 합: " + sum);
            i++;
        }
        System.out.println("1부터" + num + "까지의 합: " + sum);
    }
}
