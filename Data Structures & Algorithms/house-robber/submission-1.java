class Solution {
    public int rob(int[] nums) {

        int[] dp = new int[nums.length];

        return solve(0, nums, dp);
    }

    public int solve(int i, int[] nums, int[] dp) {

        int n = nums.length;

        if (i >= n) return 0;

        if (dp[i] != 0) return dp[i];

        int rob = nums[i] + solve(i + 2, nums, dp);

        int skip = solve(i + 1, nums, dp);

        dp[i] = Math.max(rob, skip);

        return dp[i];
    }
}
