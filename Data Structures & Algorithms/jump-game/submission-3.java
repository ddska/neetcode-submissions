class Solution {
    /*

input
[1,2,0,1,0]

[1]

    */
    public boolean canJump(int[] nums) {
        if (nums.length == 1) return true;
        boolean[] dp = new boolean[nums.length];
        dp[0] = true;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) continue;
            if (!dp[i]) continue;
            for (int m = 0; m < nums[i] && i+m+1<nums.length; m++) {
                dp[i + m + 1] = true;
            }
        }
        return dp[nums.length - 1];
    }
}
