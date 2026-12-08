class Solution {
    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1) return nums[0];

        int[] temp1 = new int[n - 1];
        int[] temp2 = new int[n - 1];

        // Exclude last house
        for (int i = 0; i < n - 1; i++) {
            temp1[i] = nums[i];
        }

        // Exclude first house
        for (int i = 1; i < n; i++) {
            temp2[i - 1] = nums[i];
        }

        return Math.max(rob1(temp1), rob1(temp2));
    }

    public int rob1(int[] nums) {

        int n = nums.length;

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return f(n - 1, nums, dp);
    }

    public int f(int index, int[] nums, int[] dp) {

        if (index == 0) return nums[index];
        if (index < 0) return 0;

        if (dp[index] != -1) return dp[index];

        int pick = nums[index] + f(index - 2, nums, dp);
        int notPick = f(index - 1, nums, dp);

        return dp[index] = Math.max(pick, notPick);
    }
}
