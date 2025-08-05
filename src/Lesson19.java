import java.util.Scanner;

public class Lesson19 {
    public static void main(String[] args) {
//        1 способ
//        int[] arr = {1, 2, 3, 4, 5, 6};
//        int len = arr.length - 1;
//        for (int i = 0; i < arr.length / 2; i++) {
//            int t = arr[i];
//            arr[i] = arr[len - i];
//            arr[len - i] = t;
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }

//        2 способ

//        int[] arr = {1, 2, 3, 4, 5, 6};
//        int[] new_arr = new int[arr.length];
//        for (int i = 0; i < arr.length; i++) {
//            new_arr[i] = arr[arr.length - 1 - i];
//
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(new_arr[i] + " ");
//        }

        //Встаньте в строй!
        //В летнем лагере при построении все дети выстраиваются в порядке возрастания величины роста (от самого низкого до самого высокого). Катя-новенькая и не знает, за кем ей встать.
        //
        //Формат входных данных
        //
        //На вход программе подается возрастающую последовательность натуральных чисел,  означающих рост каждого человека в строю и записанных через пробел.
        //
        //После этого вводится число n – рост Кати. Все числа во входных данных натуральные и не превышают 200.
        //
        //Формат выходных данных
        //
        //Необходимо вывести номер, под которым Катя должна встать в строй. Если в строю есть люди с одинаковым ростом, таким же, как у Кати, то она должна встать после них.
        //
        //Пример ввода:
        //
        //4
        //192 192 192 194
        //193
        //Пример вывода:
        //
        //4
        //Пример ввода:
        //
        //178 178 179 180 180 190
        //185
        //Пример вывода:
        //
        //6
        //Примечание. Нумерация мест в строю начинается с единицы.


        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int[] arr = new int[a];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }

        int katua = scanner.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > katua) {
                System.out.println(i + 1);
                break;
            }
        }
    }
}
