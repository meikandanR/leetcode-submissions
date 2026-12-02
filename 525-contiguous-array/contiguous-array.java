class Solution {
    public int findMaxLength(int[] nums) {

        // Pattern: Prefix Sum + HashMap
        // Approach: Convert 0 to -1 and keep 1 as +1.
        // A subarray with equal 0s and 1s will have sum = 0.
        // If the same prefix sum occurs again, the subarray
        // between those two indices has equal 0s and 1s.

        Map<Integer, Integer> map = new HashMap<>();

        int n = nums.length;
        int prefixsum = 0;
        int len = 0;

        // Prefix sum 0 exists before the array starts at index -1.
        // This helps handle balanced subarrays starting from index 0.
        map.put(0, -1);

        for (int i = 0; i < n; i++) {

            // Convert 0 to -1 and 1 to +1.
            // Equal number of 0s and 1s means their sum is 0.
            if (nums[i] == 0) {
                prefixsum--;
            } else {
                prefixsum++;
            }

            // If this prefix sum was seen before,
            // the subarray between the previous index and i
            // has sum 0, meaning equal 0s and 1s.
            if (map.containsKey(prefixsum)) {

                // Calculate the subarray length and update
                // the maximum balanced subarray length.
                len = Math.max(len, i - map.get(prefixsum));

            } else {

                // Store only the FIRST occurrence of this prefix sum.
                // The earliest index gives the longest possible length
                // when the same prefix sum appears again.
                map.put(prefixsum, i);
            }
        }

        // Return the maximum length of a contiguous subarray
        // containing equal numbers of 0s and 1s.
        return len;
    }
}