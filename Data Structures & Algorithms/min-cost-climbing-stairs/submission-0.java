class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int i = 0;
        int[] dp = new int[cost.length];
        return Math.min(solve(0, cost, dp),
                        solve(1, cost, dp));
    }

    public int solve(int i, int[] cost, int[] dp){
        int n = cost.length;
        if(i==n-1) return cost[n-1];
        if(i==n-2) return cost[n-2];
        
        if(dp[i]!=0) return dp[i];

        dp[i] =  cost[i] + Math.min(
                    solve(i+1, cost, dp),
                    solve(i+2, cost, dp)
                );
        return dp[i];
    }
}
