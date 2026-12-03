
class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {

        int total = 0;

        // Step 1: Count already satisfied customers
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) {
                total += customers[i];
            }
        }

        // Step 2: Calculate additional customers in first window
        int windowSum = 0;

        for (int i = 0; i < minutes; i++) {
            if (grumpy[i] == 1) {
                windowSum += customers[i];
            }
        }

        int maxSum = windowSum;

        // Step 3: Apply Sliding Window
        int left = 0;

        for (int right = minutes; right < customers.length; right++) {

            // Remove outgoing element
            if (grumpy[left] == 1) {
                windowSum -= customers[left];
            }

            // Add incoming element
            if (grumpy[right] == 1) {
                windowSum += customers[right];
            }

            left++;

            maxSum = Math.max(maxSum, windowSum);
        }

        // Step 4: Return total satisfied customers
        return total + maxSum;
    }
}
