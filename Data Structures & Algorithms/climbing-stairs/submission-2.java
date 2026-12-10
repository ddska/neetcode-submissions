class Solution {
    public int climbStairs(int n) {
        if (n < 3) return n;
        int prev = 1;
        int cur = 2;
        int tmp;
        for (int i = 2; i < n; i++) {
            tmp = prev + cur;
            prev = cur;
            cur = tmp;
        }
        return cur;
    }
}
