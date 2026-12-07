class Solution {
    public int equalSubstring(String s, String t, int maxCost) {

        int left = 0;
        int currentCost = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            // Calculate cost of changing current character
            int cost = Math.abs(s.charAt(right) - t.charAt(right));

            // Add cost to current window
            currentCost += cost;

            // Shrink window if budget is exceeded
            while (currentCost > maxCost) {

                int outgoingCost = Math.abs(
                    s.charAt(left) - t.charAt(left)
                );

                currentCost -= outgoingCost;

                left++;
            }

            // Update maximum valid window length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}