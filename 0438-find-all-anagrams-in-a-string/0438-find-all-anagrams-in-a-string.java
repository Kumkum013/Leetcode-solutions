import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) {
            return result;
        }

        int[] pFreq = new int[26];
        int[] windowFreq = new int[26];

        // Step 1: Count characters in p
        for (int i = 0; i < m; i++) {
            pFreq[p.charAt(i) - 'a']++;
        }

        // Step 2: Process the first window
        for (int i = 0; i < m; i++) {
            windowFreq[s.charAt(i) - 'a']++;
        }

        // Step 3: Check the first window
        if (Arrays.equals(pFreq, windowFreq)) {
            result.add(0);
        }

        // Step 4: Slide the window
        for (int right = m; right < n; right++) {

            // Remove outgoing character
            char outgoing = s.charAt(right - m);
            windowFreq[outgoing - 'a']--;

            // Add incoming character
            char incoming = s.charAt(right);
            windowFreq[incoming - 'a']++;

            // Compare frequencies
            if (Arrays.equals(pFreq, windowFreq)) {
                result.add(right - m + 1);
            }
        }

        return result;
    }
}