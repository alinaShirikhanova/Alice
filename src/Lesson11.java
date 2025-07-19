import java.util.Scanner;

public class Lesson11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//        String line = scanner.nextLine();
//        System.out.println(line.length());
//        int lastIndex = line.length() - 1;
//        System.out.println(line.charAt(lastIndex));
//
//        if (line.charAt(0) == line.charAt(lastIndex)) {
//            System.out.println("Совпадают");
//        } else {
//            System.out.println("Не совпадают");
//        }

//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        int c = scanner.nextInt();

//        int max1 = Math.max(a, b);
//        int max2 = Math.max(max1, c);
//        System.out.println(max2);

//        int max = Math.max(java.lang.Math.max(a, b), c);
//        System.out.println(max);

//        String s1 = scanner.nextLine();
//        String s2 = scanner.nextLine();
//        if (s1.length() > s2.length()){
//            System.out.println(s1);
//        } else {
//            System.out.println(s2);
//        }
//        System.out.println(Math.sqrt(16));

//        Вложенные условия
//        Тернарный оператор

//        if (){
//
//        } else if (){}
//        else{
//
//        }
//        Возраст
//        буква - пол - ж, м
//
//        int age = scanner.nextInt();
//        scanner.nextLine();
//        String g = scanner.nextLine();
////
//        if (g == "м") {
//            if (age >= 18) {
//                System.out.println("Мужчина");
//            } else {
//                System.out.println("Мальчик");
//            }
//        } else {
//            if (age >= 18) {
//                System.out.println("Женщина");
//            } else {
//                System.out.println("Девочка");
//            }
//        }
//        if (g == "м" && age >= 18) {
//            System.out.println("Мужчина");
//        } else if (g == "м" && age < 18) {
//            System.out.println("Мальчик");
//        } else if (g == "ж" && age >= 18) {
//            System.out.println("Женщина");
//        } else {
//            System.out.println("Девушка");
//        }

//        if (){
//
//        } else {
//
//        }

//        int temp = 50;
//        if (temp > 20) {
//            System.out.println("Жарко");
//        } else {
//            System.out.println("Холодно");
//        }
//        System.out.println(temp > 20 ? "Жарко" : "Холодно");


//        Вывести "Хорошая оценка" , если баллов больше 70, а иначе "Плохая оценка"
//        int a = 70;
//        System.out.println(a > 70 ? "Хорошая оценка" : "Плохая оценка");

//        String res = a > 70 ? "Хорошая оценка" : "Плохая оценка";
//        int a = 45;
//        int b = 50;
//        int res = a > b ? a : b;
//        System.out.println(res);

//        2 переменных типа char и если они равны, тогда вернуть 'Р',  а иначе 'Н'

//        char a1 = 'F';
//        char a2 = 'A';
//        char res = a1 == a2? 'P': 'H';
//        System.out.println(res);
//
//        int a = 10;
//        a = a + 1;
//        a += 1;
//        a += 10;
//        a -= 5;
//        a *= 2;
//        a /= 3;
//        a %= 10;
//        System.out.println(a + 1);
//        System.out.println(a);
        int a = 10;
//        System.out.println(a++);
//        System.out.println(a);
//        System.out.println(++a);
        int res = a++ + ++a - a++;
        System.out.println(res);
    }
}
