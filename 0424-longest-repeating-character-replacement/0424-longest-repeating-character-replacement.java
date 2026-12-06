class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;
        for(int right=0;right <s.length();right++ )
        {
            char ch = s.charAt(right);
            // increase frequency of each character
            freq[ch - 'A']++;
            // update maximum frequency
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);
            // calculate window size
            int windowSize = right - left + 1;

            // shrink if replacement exceed k
            if (windowSize - maxFreq > k)
            {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            // update maximum valid window size
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
        
    }
}