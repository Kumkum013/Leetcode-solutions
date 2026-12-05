import java.util.*;

class Solution {
    public int longestEqualSubarray(List<Integer> nums, int k) {

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        // Store the indices of each number
        for (int i = 0; i < nums.size(); i++) {

            int value = nums.get(i);

            map.putIfAbsent(value, new ArrayList<>());

            map.get(value).add(i);
        }

        int maxLength = 0;

        // Process each number separately
        for (List<Integer> positions : map.values()) {

            int left = 0;

            for (int right = 0; right < positions.size(); right++) {

                // Calculate elements that need to be deleted
                while (positions.get(right) - positions.get(left)
                        - (right - left) > k) {

                    left++;
                }

                // Number of equal elements retained
                maxLength = Math.max(maxLength, right - left + 1);
            }
        }

        return maxLength;
    }
}