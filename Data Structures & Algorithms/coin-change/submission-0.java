class Solution {
    public int coinChange(int[] coins, int amount) {
        //int[] dp = new int[]
        // Arrays.sort(coins);
        int count = 0;
        // int left = amount;
        
        // q.add(amount);
        int[] dp = new int[amount + 1];

        for (int i = 1; i <= amount; i++) {
            int res = Integer.MAX_VALUE;
            for (int c: coins) {
                int left = i - c;
                if (left >= 0 && dp[left] >= 0 && dp[left] != Integer.MAX_VALUE) {
                    res = Math.min(res, dp[left] + 1);
                }
                
            }
            dp[i] = res;
        }
        if (Integer.MAX_VALUE == dp[amount]) return -1;
        return dp[amount];
    }
}
