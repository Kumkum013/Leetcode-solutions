class Solution {
    public int takeCharacters(String s, int k) {

        int[] count = new int[3];

        // Step 1: Count total occurrences
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        // Step 2: Check whether taking k of each is possible
        if (count[0] < k || count[1] < k || count[2] < k) {
            return -1;
        }

        // Step 3: Find maximum allowed characters in middle
        count[0] -= k;
        count[1] -= k;
        count[2] -= k;

        int left = 0;
        int maxWindow = 0;

        // Step 4: Sliding Window
        for (int right = 0; right < s.length(); right++) {

            count[s.charAt(right) - 'a']--;

            while (count[s.charAt(right) - 'a'] < 0) {
                count[s.charAt(left) - 'a']++;
                left++;
            }

            maxWindow = Math.max(maxWindow, right - left + 1);
        }

        // Step 5: Minimum minutes required
        return s.length() - maxWindow;
    }
}