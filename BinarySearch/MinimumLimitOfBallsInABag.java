import java.util.Scanner;

public class MinimumLimitOfBallsInABag {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int count = input.nextInt();
            int maxOperations = input.nextInt();
            int[] nums = new int[count];

            for (int i = 0; i < count; i++) {
                nums[i] = input.nextInt();
            }

            System.out.println(new Solution().minimumSize(nums, maxOperations));
        }
    }
}

class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int low = 1;
        int high = 0;

        for (int balls : nums) {
            high = Math.max(high, balls);
        }

        while (low < high) {
            int limit = low + (high - low) / 2;
            long operations = 0;

            for (int balls : nums) {
                operations += (balls - 1) / limit;
                if (operations > maxOperations) {
                    break;
                }
            }

            if (operations <= maxOperations) {
                high = limit;
            } else {
                low = limit + 1;
            }
        }

        return low;
    }
}
