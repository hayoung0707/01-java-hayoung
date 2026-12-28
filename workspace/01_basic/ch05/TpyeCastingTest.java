package ch05;

public class TpyeCastingTest {
    public static void main(String[] args){
        int a = 2100000000;
//        double b = (double)a; // 명시적 형변환이 필요 없다. int -> double니까.

        double b = a; // 묵시적 형변환, 자동으로 형변환 해줌
        System.out.println(a + " -> " + b);

        double pi = 3.14;
        int p = (int)pi; // 명시적 형볒환, double -> int

        System.out.println(pi + " -> " + p);
    }
}
