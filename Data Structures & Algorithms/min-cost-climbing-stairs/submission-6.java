class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return Math.min(solution(0, cost, dp),
                        solution(1, cost, dp));
    }

    public int solution(int i, int[] cost, int[] dp) {

        if (i >= cost.length) return 0;

        if (dp[i] != -1) return dp[i];

        dp[i] = cost[i] + Math.min(
            solution(i + 1, cost, dp),
            solution(i + 2, cost, dp)
        );

        return dp[i];
    }
}
