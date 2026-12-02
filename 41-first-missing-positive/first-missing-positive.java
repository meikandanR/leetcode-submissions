
class Solution {
    public int firstMissingPositive(int[] nums) {

        int n = nums.length;

        // Step 1: Replace invalid numbers with n + 1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }

        // Step 2: Mark the index of each present number as negative
        for (int i = 0; i < n; i++) {

            int num = Math.abs(nums[i]);

            if (num > n) {
                continue;
            }

            if (nums[num - 1] > 0) {
                nums[num - 1] = -nums[num - 1];
            }
        }

        // Step 3: Find the first positive number
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }

        // All numbers from 1 to n are present
        return n + 1;
    }
}
