import java.util.Scanner;

public class Lesson4 {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int a = scanner.nextInt();
//        System.out.println("Следующее число для числа " + a + " - " + (a + 1) + ".");
//        System.out.println("Предыдущее число для числа " + a + " - " + (a - 1)+ ".");

//        int a = 12;
//        int b = 30;
        // Ошибочное решение:
//        a = b;
//        b = a;
        // Правильное решение:

        int a = 12;
        int b = 30;
        int temp = a;
        a = b;
        b = temp;


//        Scanner scanner = new Scanner(System.in);
//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        int temp = a;
//        a = b;
//        b = temp;
//        System.out.println(b + " " + a);
//        Scanner scanner = new Scanner(System.in);
//        int a = scanner.nextInt();
//        System.out.println(a % 10);

        int n = 2314;
        System.out.println(n / 100 % 10);
    }
}
