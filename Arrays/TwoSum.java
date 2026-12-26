import java.util.Arrays;

public class Solution {

    public static int[] twoSum(int[] num, int target) {

        for (int i = 0; i < num.length; i++) {

            for (int j = i + 1; j < num.length; j++) {

                if (num[i] + num[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{};
    }

    public static void main(String[] args) {

        int[] num = {2, 7, 9, 8};
        int target = 9;

        System.out.println("Two Sum equal: " +
                Arrays.toString(twoSum(num, target)));
    }
}
