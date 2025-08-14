import java.util.Scanner;

public class Lesson20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5};
        int index = arr.length - 1;
        int k = sc.nextInt() % arr.length;
        for (int j = 0; j < k; j++) {
            int last = arr[index];

            for (int i = index; i > 0; i--) {
                arr[i] = arr[i - 1];
            }

            arr[0] = last;
        }
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }





//
//        int n = sc.nextInt();
//        int[] arr = new int[n];
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = sc.nextInt();
//        }
//
//        int k = sc.nextInt() % n;
//        int[] newArr = new int[n];
//
//        for (int i = 0; i < arr.length; i++) {
//            newArr[(i + k) % n] = arr[i];
//        }
//
//        for (int i = 0; i < n; i++) {
//            System.out.print(newArr[i] + " ");
//        }

    }
}
