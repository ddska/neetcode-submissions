class Solution {
    private int findMin(int[] nums, int start, int end) {
        if (start == end) {
            return nums[start];
        }
        
        if (nums[start] < nums[end]) return nums[start];
        if ((end - start) == 1) {
            return Math.min(nums[start], nums[end]);
        }

        int m = start + ((end - start) / 2);
        if (nums[start] < nums[m]) {
            //left is sorted
            return findMin(nums, m, end);
        } else {
            //right is sorted
            return findMin(nums, start, m);
        }
    
    }

    public int findMin(int[] nums) {
        return findMin(nums, 0, nums.length - 1);
    }
}
