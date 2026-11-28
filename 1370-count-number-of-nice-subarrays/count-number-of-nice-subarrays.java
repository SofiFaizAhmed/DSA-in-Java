class Solution {
    public int numberOfSubarrays(int[] nums, int k) {

        // Stores prefix sum and its frequency
        HashMap<Integer, Integer> map = new HashMap<>();

        // Empty prefix sum occurs once
        map.put(0, 1);

        int prefix = 0;
        int count = 0;

        for (int num : nums) {

            // Count odd numbers
            if (num % 2 != 0) {
                prefix++;
            }

            // Find required previous prefix
            int required = prefix - k;

            // Add number of valid previous prefixes
            count += map.getOrDefault(required, 0);

            // Store current prefix frequency
            map.put(prefix, map.getOrDefault(prefix, 0) + 1);
        }

        return count;
    }
}