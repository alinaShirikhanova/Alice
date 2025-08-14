public class Lesson21 {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3, 10},
                {4, 5, 6, 11},
                {7, 8, 9, 12}
        };
//        System.out.println(arr[0][3]);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.println(arr[i][j]);
            }
        }
    }
}

class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l = 0, r = Integer.MAX_VALUE;
        while (l + 1 < r) {
            int mid = l + (r - l) / 2;
            if (check(weights, days, mid)) {
                r = mid;
            } else {
                l = mid;
            }
        }
        return r;
    }

    public static boolean check(int[] arr, int days, int cargo) {
        int weight = 0, tripDay = 1;
        for (int i : arr) {
            if (weight + i <= cargo) {
                weight += i;
            } else {
                tripDay++;
                weight = i;
            }
        }
        return days >= tripDay;
    }
}