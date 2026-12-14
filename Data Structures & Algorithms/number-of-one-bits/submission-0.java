class Solution {
    public int hammingWeight(int n) {
        int res = 0;
        int t = n;
        while (t != 0) {
            res += t & 1;
            t >>>= 1;
        }
        return res;
    }
}
