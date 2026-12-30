package ch08;

//첫달에 1원 매달 두배씩
//3년재되는 날에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args){
        int month; //근무달
        long salary = 1L; //월급

        for(month = 1; month <3; month++){
            System.out.println(month + "개월 차 salary : " + salary);
            salary *= 2;
        }

        System.out.println(month + "달의 월급: " + salary);
    }
}
