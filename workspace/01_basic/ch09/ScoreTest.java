package ch09;

// 국어, 영어, 수학 점수를 이용해 총점과 평균 계산
public class ScoreTest {
    public static void main(String[] args){
        // 과목 3개 , 사람은 둘
        int haruKor = 100; //하루의 국어
        int haruEng = 90;
        int haruMath = 85;

        int namuKor = 90; //나무의 국어
        int namuEng = 80;
        int namuMath = 75;

        // 각 학생의 총점과 평균을 출력할 것.
        int haruSum = haruEng + haruKor + haruMath;
//        double haruAvg = Math.round(haruSum / 3.0) ; //평균
        double haruAvg = haruSum / 3.0 ; //평균
        haruAvg = Math.round(haruAvg * 10) / 10.0;
        System.out.println("하루 총점: " + haruSum + ", 하루 평균: "+ haruAvg);

        int namuSum = namuEng + namuKor + namuMath;
        double namuAvg = Math.round(namuSum / 3.0);
        System.out.println("나무 총점: " + namuSum + ", 하루 평균: "+ namuAvg);


        // 반 총점과 평균 출력
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3 * 2.0);

        System.out.println("전체 총점: " + totalSum);
        System.out.println("전체 평균: " + totalAvg);
    }
}
