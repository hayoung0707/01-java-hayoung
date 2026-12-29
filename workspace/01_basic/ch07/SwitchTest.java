package ch07;

// 입력받은 월의 마지막 날짜 출력
public class SwitchTest {
    public static void main(String[] args){
        int month = 13;

        // version 3
        switch (month){
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + " : 30days");
                break;
            case 2:
                System.out.println(month + " : 28days");
                break;
            default:
                System.out.println(month + " : 31days");
                break;
        }
        // version 2
//        switch (month){
//            case 1:
//            case 3:
//            case 5:
//            case 7:
//            case 8:
//            case 10:
//            case 12:
//                System.out.println(month + " : 31days");
//                break;
//            case 4:
//            case 6:
//            case 9:
//            case 11:
//                System.out.println(month + " : 30days");
//                break;
//            case 2:
//                System.out.println(month + " : 28days");
//                break;
//            default:
//                System.out.println(month + "월 은 존재하지 않습니다.");
//        }
    }
}
