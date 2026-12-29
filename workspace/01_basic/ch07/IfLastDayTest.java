package ch07;

// 입력받은 월의 마지막 날짜를 출력하세요(윤달은 제외)
public class IfLastDayTest {
    public static void main(String[] args){
        int month = 9;

        if(month == 2)
        {
            System.out.println(month + " Last day : 28days");
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println(month + " Last day : 30days");
        } else {
            System.out.println(month + " Last day : 31days");
        }



//        if(month == 1 || month == 3|| month == 7|| month == 8|| month == 10|| month == 12)
//        {
//            System.out.println(month + " Last day : 31days");
//        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
//            System.out.println(month + " Last day : 30days");
//        } else {
//            System.out.println(month + " Last day : 28days");
//        }


//        if(month == 1){
//            System.out.println(month + " Last day : 31days");
//        }else if(month == 2){
//            System.out.println(month + " Last day : 28days");
//        }
//        else if(month == 3){
//            System.out.println(month + " Last day : 31days");
//        }
//        else if(month == 4){
//            System.out.println(month + " Last day : 30days");
//        }
//        else if(month == 5){
//            System.out.println(month + " Last day : 31days");
//        }
//        else if(month == 6){
//            System.out.println(month + " Last day : 30days");
//        }
//        else if(month == 7){
//            System.out.println(month + " Last day : 31days");
//        }else if(month == 8){
//            System.out.println(month + " Last day : 31days");
//        }else if(month == 9){
//            System.out.println(month + " Last day : 30days");
//        }
//        else if(month == 10){
//            System.out.println(month + " Last day : 31days");
//        }else if(month == 11){
//            System.out.println(month + " Last day : 30days");
//        }else if(month == 12){
//            System.out.println(month + " Last day : 31days");
//        }
    }
}
