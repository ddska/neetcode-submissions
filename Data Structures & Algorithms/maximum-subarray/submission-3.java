class Solution {
    public int maxSubArray(int[] nums) {
        if (nums.length == 1) return nums[0];

        int maxSum = nums[0];
        int prevSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (prevSum > 0) {
                prevSum += nums[i];
            } else {
                // if (nums[i] > 0) {
                    prevSum = nums[i];    
                // } else {
                    // prevSum = 0;
                // }
            }
            maxSum = Math.max(maxSum, prevSum);
        }
        return maxSum;
    }
}
