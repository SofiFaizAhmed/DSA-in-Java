class Solution {
    public int numSubseq(int[] nums, int target) {

        int mod = 1_000_000_007;
        Arrays.sort(nums);

        int n = nums.length;

        int[] power = new int[n];
        power[0] = 1;

        for (int i = 1; i < n; i++) {
            power[i] = (int)((power[i - 1] * 2L) % mod);
        }

        int left = 0;
        int right = n - 1;
        int count = 0;

        while (left <= right) {

            if (nums[left] + nums[right] <= target) {

                count = (int)((count + (long)power[right - left]) % mod);

                left++;

            } else {
                right--;
            }
        }

        return count;
    }
}