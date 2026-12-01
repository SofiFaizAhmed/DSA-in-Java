
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Initially prefix sum 0 appeared once
        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {

            // Calculate current prefix sum
            sum += num;

            // Find required previous prefix sum
            int needed = sum - goal;

            // If it exists, add its frequency
            if (map.containsKey(needed)) {
                count += map.get(needed);
            }

            // Store/update current prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
