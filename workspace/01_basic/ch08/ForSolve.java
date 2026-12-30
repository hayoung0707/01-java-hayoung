package ch08;

public class ForSolve {
    public static void main(String[] args){
        int i = 1;
        int sum = 0;
        //1~100 합계
        for(i = 1; i<= 100; i++){
            sum += i;
        }
        System.out.println("1~100 합계:" + sum);
        //1~100 홀수 합계
        sum = 0;
        for(i = 1;i<=100;i = i +2){
            sum += i;
        }
        System.out.println("1~100 홀수 합계" + sum);
        //1~100 짝수 합계
        sum = 0;
        for(i = 2;i<=100;i += 2){
            sum +=i;
        }
        System.out.println("1~100 짝수 합계" + sum);

//        sum = 0;
//        int j = 1;
//        for(i = 1;i<=50;i++){
//            sum = sum + j;
//            j += 2;
//        }
//        System.out.println("1~100 홀수 합계" + sum);
//
//        sum = 0;
//        j = 2;
//        for(i = 1;i<=50;i++){
//            sum = sum + j;
//            j += 2;
//        }
//        System.out.println("1~100 짝수 합계" + sum);
    }
}
