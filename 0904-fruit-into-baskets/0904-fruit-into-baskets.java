import java.util.HashMap;

class Solution {

    public int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < fruits.length; right++) {

            // Add current fruit to HashMap
            map.put(fruits[right],
                    map.getOrDefault(fruits[right], 0) + 1);

            // If more than 2 distinct fruits, shrink window
            while (map.size() > 2) {

                int fruit = fruits[left];

                map.put(fruit, map.get(fruit) - 1);

                // Remove fruit if its frequency becomes 0
                if (map.get(fruit) == 0) {
                    map.remove(fruit);
                }

                left++;
            }

            // Calculate maximum window length
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}