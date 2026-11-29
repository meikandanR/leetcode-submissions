import java.util.*;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        Map<Integer, Integer> map = new HashMap<>();

        // Step 1: Build frequency map using arr1
        for (int num : arr1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        // Step 2: Add elements according to arr2 order
        for (int num : arr2) {

            int count = map.get(num);

            for (int i = 0; i < count; i++) {
                result.add(num);
            }

            // Mark this element as already processed
            map.remove(num);
        }

        // Step 3: Collect remaining elements
        List<Integer> remaining = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int num = entry.getKey();
            int count = entry.getValue();

            for (int i = 0; i < count; i++) {
                remaining.add(num);
            }
        }

        // Step 4: Sort remaining elements in ascending order
        Collections.sort(remaining);

        // Step 5: Append remaining elements to result
        result.addAll(remaining);

        // Step 6: Convert ArrayList<Integer> to int[]
        int[] answer = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }
}