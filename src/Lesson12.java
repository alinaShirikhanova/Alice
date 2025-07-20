import java.util.Scanner;

public class Lesson12 {
    public static void main(String[] args) {
        import java.util.Scanner;

        public class Main {
            public static void main(String[] args) {
// for (int i = 1; i <= 5; i++) {
// System.out.println(i);
// }
// for (int i = 5; i >= 1; i--){
// System.out.println(i);
// }

// for (int i = 1; i <= 100; i++) {
// if (i % 2 == 0) {
// System.out.println(i);
// }
//// }
//// ПОльзователь вводит число n
// РАспечатать все числа от 1 до 100 которые делятся на n
// Двузначные числа - от 10 до 99
// Делятся на n
// Посчитать их сумму

// int sum = 0;
// sum += 10;

// 10 12 14 16
                Scanner scanner = new Scanner(System.in);
                int n = scanner.nextInt();

                int sum = 0;
                for (int i = 1; i < 100; i++) {
                    if (i % n == 0) {
                        sum += i;
                    }
                }
                System.out.println(sum);
            }
        }
    }
}
