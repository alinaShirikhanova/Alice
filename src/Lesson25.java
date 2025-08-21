import java.util.Scanner;

public class Lesson25 {
    public static void main(String[] args) {
//        String line = "Hello";
//        char[] chars = {'h', 'e', 'l', 'l', 'o', 'f', 'r', 'i', 'e', 'n', 'd', 's'};
//        String l = new String(chars);
//        System.out.println(l);
//        String l1 = new String(chars, 5, 7);
//        System.out.println(l1);
        Scanner sc = new Scanner(System.in);
//
//        String line1 = sc.nextLine();
//        String line2 = sc.nextLine();
//        System.out.println(line2.equals(line1));
//        System.out.println(line1.equalsIgnoreCase(line2));

//        int a = 3;
//        int b = 3;

//        String phone = sc.nextLine();

//        System.out.println(phone.charAt(0) == '+' && phone.charAt(1) == '7');
//        System.out.println(phone.startsWith("+7"));
//        if (phone.startsWith("+7", 3)){
//            System.out.println("Корректно");
//        } else {
//            System.out.println("Некорректно");
//        }

//if (phone.endsWith("+4"))

//        Если строка заканчивается точкой - предложение
//        вопросительным знаком - вопрос
//        восклицательный знак - восклицание

        String name = "Alina.";
//        System.out.println(name.contains("."));
//        if (name.contains(".")){
//            System.out.println("Некорректно!");
//        } else {
//            System.out.println("Корректно");
//        }


//        Проверить, содержит ли пароль хотя бы одну цифру
//        String digits = "0123456789";
////            ЕСЛИ очередной символ содержится в строке digits
////            (digits содержит символ)
//        String password = sc.nextLine();
//        boolean hasDigit = false;
//        for (int i = 0; i < password.length(); i++) {
//            String h = password.charAt(i) + "";
//            if (digits.contains(h)){
//                hasDigit = true;
//                break;
//            }
//        }
//        if (hasDigit) {
//            System.out.println("надёжно");
//        } else {
//            System.out.println("ненадежно");
//        }


        String line = "малако";

        line = line.replace("а", "о");
        System.out.println(line);
    }
}
