import java.util.Scanner;

public class Lesson7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        char next = scanner.next().charAt(0);
//        System.out.println(next);
//        boolean b = scanner.nextBoolean();
//        System.out.println(b);

//         if - если
//        else - иначе
        int age = scanner.nextInt();
        if (age > 18) {
            System.out.println("Проходите");
            System.out.println("Приятного просмотра");
        } else {
            System.out.println("Вам будет слишком страшно");
        }


//        double a = scanner.nextDouble();
//        if (a > 50) {
//            System.out.println("Можешь купить пирожок");
//        }


//        ПОльзователь вводит кол-во рублей. Если оно больше 50, тогда распечатать "Можешь купить пирожок"


    }
}
