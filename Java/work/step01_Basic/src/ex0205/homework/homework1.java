package ex0205.homework;

public class homework1 {

    public static void main(String[] args) {
        int[][] array = {
                {95, 86},
                {83, 92, 96},
                {78, 83, 93, 87, 88}
        };

        int sum = 0;
        double avg = 0.0;
        int count = 0; // 전체 요소 개수

        // 전체 합 구하기
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                sum += array[i][j];
                count++;
            }
        }

        // 평균 구하기
        avg = (double) sum / count;

        System.out.println("전체 합: " + sum);
        System.out.println("전체 평균: " + avg);
    }
}
