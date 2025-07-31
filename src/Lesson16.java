import java.util.Scanner;

public class Lesson16 {
    public static void main(String[] args) {
//        Распечатать все числа от a до b, которые НЕ делятся на 3
        Scanner sc = new Scanner(System.in);

//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        // continue - продолжать
//        for (int i = a; i <= b; i++) {
//            if (i % 3 != 0) {
//                System.out.println(i);
//            }
//        }
//
//        for (int i = a; i <= b; i++) {
//            if (i % 3 == 0)
//                continue;
//            System.out.println(i);
//        }
//        Распечатать все числа от a до b, которые не делятся на 10
//        for (int i = 0; i < 100; i++) {
//            System.out.println(i);
//        }

//        int i = 0;
//        while (i < 1000){
//            System.out.println(i++);
//        }


//        int n = sc.nextInt();
//
//        while (n != 0) {
//            System.out.println(n);
//            n = sc.nextInt();
//        }
        int n;
        do {
            n = sc.nextInt();
            System.out.println(n);
        } while (n != 0);

        float f = sc.nextFloat();

//        Вложенные циклы
//        Распечатать 0 1 2 3 ... 23
        for (int i = 0; i <= 23; i++) {
            for (int j = 0; j <= 59; j++) {
                System.out.println(i + " часов " + j + " минут");
            }
        }
    }
}
