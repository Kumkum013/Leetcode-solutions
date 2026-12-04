class Solution {

    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {

        int totalSatisfied = 0;

        int currentWindow = 0;

        int maxWindow = 0;

        for (int i = 0; i < customers.length; i++) {

            // Count already satisfied customers
            if (grumpy[i] == 0) {
                totalSatisfied += customers[i];
            }

            // Add unsatisfied customers to window
            if (grumpy[i] == 1) {
                currentWindow += customers[i];
            }

            // Remove outgoing element
            if (i >= minutes) {

                if (grumpy[i - minutes] == 1) {
                    currentWindow -= customers[i - minutes];
                }
            }

            // Update maximum window
            maxWindow = Math.max(maxWindow, currentWindow);
        }

        return totalSatisfied + maxWindow;
    }
}