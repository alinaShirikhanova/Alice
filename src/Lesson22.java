import java.util.Scanner;

public class Lesson22 {
    public static void main(String[] args) {
//        int[][] arr = {
//                {10,12, 14},
//                {90, 12, 34},
//                {12, 9, 5},
//                {14, 34, 7}
//        };
//        System.out.println(arr[2][1]);
//        for (int i = 0; i < 4; i++) {
//            for (int j = 0; j < 3; j++) {
//                System.out.print(arr[i][j] + " ");
//            }
//            System.out.println();
//        }
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // кол-во вложенных массивов (кол-во строк)
        int m = sc.nextInt();
        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }





    }
}
