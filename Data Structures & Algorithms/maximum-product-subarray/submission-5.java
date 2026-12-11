class Solution {
    public int maxProduct(int[] nums) {
        int max = 1;
        int min = 1;
        int res = nums[0];
        for (int i = 0; i < nums.length; i++) {
            int curMax = Math.max(max  * nums[i], min * nums[i]);
            curMax = Math.max(curMax, nums[i]);
            int curMin = Math.min(max  * nums[i], min * nums[i]);
            curMin = Math.min(curMin, nums[i]);
            max = curMax;
            min = curMin;
            res = Math.max(max, res);
        }

        return res;
    }
}
