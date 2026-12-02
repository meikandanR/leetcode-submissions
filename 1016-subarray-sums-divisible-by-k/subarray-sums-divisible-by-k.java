class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        // Pattern: Prefix Sum + HashMap (Remainder Frequency)
        // Same remainder between two prefix sums means
        // the subarray sum between them is divisible by k.

        Map<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        // Imaginary prefix sum before index 0 has remainder 0.
        // This helps count subarrays starting from index 0.
        map.put(0, 1);

        for (int num : nums) {

            // Calculate running prefix sum.
            prefixSum += num;

            // Find remainder of current prefix sum.
            int remainder = prefixSum % k;

            // Java can produce negative remainders.
            // Convert them into a non-negative remainder.
            if (remainder < 0) {
                remainder += k;
            }

            // Every previous occurrence of this remainder
            // forms a subarray divisible by k.
            count += map.getOrDefault(remainder, 0);

            // Store/update the frequency of this remainder.
            map.put(remainder,
                    map.getOrDefault(remainder, 0) + 1);
        }

        return count;
    }
}