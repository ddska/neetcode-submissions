class Solution {
    public int search(int[] nums, int target) {
        int size = nums.length;
        if (size == 1) {
            return nums[0] == target ? 0 : -1;
        }
        int mid = size / 2;
        int left = 0;
        int right = size -1;
        while (left <= right) {
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            mid = left + ((right - left) / 2);
        }
        return -1;
    }
}
