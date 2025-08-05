import java.util.function.DoubleToIntFunction;
import java.util.function.Function;

public class Lesson18 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 6, 1, 2, 10};
        int cnt = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]){
                cnt++;
            }
        }
        Function<Integer, Integer> doubleToIntFunction = a -> a + 1;
//        Посчитать, сколько элементов меньше своего правого соседа
    }
}
