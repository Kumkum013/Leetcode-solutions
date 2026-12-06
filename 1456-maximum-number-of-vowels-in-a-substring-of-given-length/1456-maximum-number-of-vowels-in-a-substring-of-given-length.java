class Solution {
    public int maxVowels(String s, int k) {

        int count = 0;
        int maxVowels = 0;

        // Step 1: Process the first window
        for (int i = 0; i < k; i++) {

            if (isVowel(s.charAt(i))) {
                count++;
            }
        }

        maxVowels = count;

        // Step 2: Slide the window
        for (int right = k; right < s.length(); right++) {

            // Remove outgoing character
            if (isVowel(s.charAt(right - k))) {
                count--;
            }

            // Add incoming character
            if (isVowel(s.charAt(right))) {
                count++;
            }

            // Update maximum
            maxVowels = Math.max(maxVowels, count);
        }

        return maxVowels;
    }

    // Helper method to check vowels
    private boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i'
                || ch == 'o' || ch == 'u';
    }
}