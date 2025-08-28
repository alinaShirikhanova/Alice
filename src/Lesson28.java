import java.util.Scanner;

public class Lesson28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int s = sc.nextInt();
//        doHomework();
//        String n = "Петя";
////        printCard(n);
        printCard("Катя", 12);
//        System.out.println(name);
//        Параметры - это переменные в методе, в которые присваиваются
//        Аргументы - передаваемые в метод значения

        int[] prices = {23, 34, 76, 89, 14};
        int sum = 0;
        for (int i = 0; i < prices.length; i++) {
            sum += printTotalPrice(prices[i],5);
        }

    }
//    void - пустота

    static int printTotalPrice(int price, int amount) {
        return price * amount;

    }

    static void printCard(String name, int age) {
        System.out.println("С днем рождения, " + name);
    }

    static void doHomework() {
        System.out.println("Достал рюкзак");
        System.out.println("Достал дневник");
    }

}

// Реализовать метод, принимающий число n - цена товара
// и выводящий в консоль "Цена: <цена товара>"


//Реализовать метод, принимающий массив и индекс и выводящий элемент массива под индексом, который пришел