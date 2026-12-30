package ch08;

// 10부터 1까지 카운트다운
public class ForCountDownTest {
    public static void main(String[] args) throws InterruptedException {
        for(int i = 10; i>0;i--){
            System.out.println("i : " + i);
            Thread.sleep(1000);
        }
        System.out.println("27년이라니 내가 25살이라니이");
    }
}
