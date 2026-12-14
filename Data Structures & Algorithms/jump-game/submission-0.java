class Solution {
    public boolean canJump(int[] nums) {
        if (nums.length == 1) return true;
        
        int i = nums.length - 2;
        int end = nums.length - 1;
        while (i >= 0) {
            if (i + nums[i] >= end) {
                end = i;
            }
            i--;
        }
        return end == 0;
    }
}
