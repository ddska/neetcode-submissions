class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        //min k = ceil( sum(piles) / h)
        //max k = max(piles)
        int sum = 0;
        int maxK = 0;
        for (int i = 0; i < piles.length; i++) {
            sum += piles[i];
            maxK = Math.max(maxK, piles[i]);
        }
        int minK = Math.ceilDiv(sum, h);
        int l = minK;
        int r = maxK;
        //int[] hours = new int[maxK - minK + 1];
        while (l <= r) {
            int m = l + ((r - l) / 2);
            int hM = eatingHours(piles, m, h);
            if (hM == -1 || hM > h) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return l;
    }

    private int eatingHours(int[] piles, int k, int h) {
        int res = 0;
        for (int i = 0; i < piles.length; i++) {
            if (res > h) return -1;
            res += Math.ceilDiv(piles[i], k);
        }
        return res;
    }
}
