import java.util.HashSet;

class Solution {

    public int maximumUniqueSubarray(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        int left = 0;
        int currentSum = 0;
        int maxSum = 0;

        for (int right = 0; right < nums.length; right++) {

            // Remove duplicates from the window
            while (set.contains(nums[right])) {

                set.remove(nums[left]);

                currentSum -= nums[left];

                left++;
            }

            // Add current element
            set.add(nums[right]);

            currentSum += nums[right];

            // Update maximum sum
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}