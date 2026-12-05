import java.util.HashMap;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        long sum = 0;
        long maxSum = 0;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right];

            map.put(nums[right],
                    map.getOrDefault(nums[right], 0) + 1);

            if (right - left + 1 == k) {

                // Update answer ONLY if all elements are distinct
                if (map.size() == k) {
                    maxSum = Math.max(maxSum, sum);
                }

                int outgoing = nums[left];

                sum -= outgoing;

                map.put(outgoing, map.get(outgoing) - 1);

                if (map.get(outgoing) == 0) {
                    map.remove(outgoing);
                }

                left++;
            }
        }

        return maxSum;
    }
}