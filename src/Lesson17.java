import java.util.Scanner;

public class Lesson17 {
    public static void main(String[] args) {
//        int m1 = 5;
//        int m2 = 5;
//        int m3 = 5;
//        int m4 = 5;
//        int m5 = 5;
//        int m6 = 5;
//        int m7 = 5;
//        System.out.println(m1 + " " + m2);
//            1 способ
//        int[] marks = {1, 2, 3, 4, 5, 5, 5, 5};
//        double[] numbers = {1.0, 29, 3.0, 4, 5, 6, 7, 7};
//        System.out.println(marks[0]);
//        System.out.println(marks[1]);
//        System.out.println(marks[2]);
//        System.out.println(marks[3]);
//        System.out.println(marks[4]);
//        System.out.println(marks[5]);
//        System.out.println(marks[6]);
//        System.out.println(marks[7]);
//        for (int i = 0; i < 8; i++) {
//            System.out.println(marks[i]);
//        }
//        System.out.println(marks[9]);// ошибка
//        System.out.println(marks);
//        System.out.println(numbers);


//        int[] marks = {1, 2, 3, 4, 5};
//        double[] numbers = {1.0, 29, 3.0, 4, 5, 6, 7, 7, 34};
//        System.out.println(marks.length);
//        for (int i = 0; i < marks.length; i++) {
//            System.out.println(marks[i]);
//        }


//        int[] marks = {1, 2, 3, 4, 5, 5, 5, 5};

//        int[] arr = new int[5];
//        char[] arr1 = new char[5];
//        boolean[] arr2 = new boolean[5];
//        String[] arr3 = new String[5];
//        System.out.println();
        Scanner sc = new Scanner(System.in);
//        int[] arr = new int[5];
//        System.out.println(arr[0]);
//        arr[0] = sc.nextInt();
//        arr[1] = sc.nextInt();
//        arr[2] = sc.nextInt();
//        arr[3] = sc.nextInt();
//        arr[4] = sc.nextInt();
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = sc.nextInt();
//        }

//      3 способ
//        int[] arr1 = new int[]{1, 2, 3, 4, 5, 5};
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i += 2) {
            System.out.println(arr[i]);
        }
    }
}
