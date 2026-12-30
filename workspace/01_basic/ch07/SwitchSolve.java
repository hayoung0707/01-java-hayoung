package ch07;

public class SwitchSolve {
    public static void main(String[] args){
        // ADMIN일 경우, 관리자 권한 출력
        // USER일 경우, 일반 사용자 출력
        // 둘 다 아닐 경우 권한 없음 출력
        String role = "ADMIN"; //ADMIN 또는 USER

        // SUN, SAT 일 경우, 주말 출력
        // MON, TUE, WED, FRI, 평일 출력
        // 그 외, 알 수 없음 출력
        String day =  "FRI"; //월화수목금토일

        // 1이면 하나, 2면 둘, 그 외 기타 출력
        int number = 3; // 1 || 2

        String result = "";

        switch (role){
            case "ADMIN":
                result += "관리자 권한";
                break;
            case "USER":
                result += "일반 사용자";
                break;
            default: result += "권한 없음.";
        }
        result += "\n";

        //switch expression 표현식으로 구현
        switch (role){
            case "ADMIN" -> result += "관리자권한";
            case "USER" -> result += "일반 사용자";
            default ->  result += "권한 없음.";
        }

        switch (day){
            case "SUN":
            case "SAT":
                result += "주말";
                break;
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                result += "평일";
                break;
            default: result += "알 수 없음";
        }
        result += "\n";

        //switch expression
        switch (day){
            case "SUN","SAT" -> result += "주말";
            case "MON","TUE","WED","THU","FRI" -> result += "평일";
            default -> result += "알 수 없음";
        }

        switch (number){
            case 1:
                result += "하나";
                break;
            case 2:
                result += "둘";
                break;
            default: result += "기타";
        }

        //이것도 바꿔보자
        result += switch (number){
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };

        System.out.println(result);
    }
}
