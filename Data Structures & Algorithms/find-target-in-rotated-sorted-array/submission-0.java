class Solution {
    public int search(int[] nums, int target) {
        if (nums.length == 1) {
            if (nums[0] == target) return 0;
            else return -1;
        }
        int l = 0;
        int r = nums.length - 1;
        int m = (r - l) / 2;
        while (true) {
            if (r == l) {
                if (nums[l] == target) return l;
                else return -1;
            }
            if ((r-l) == 1) {
                if (nums[l] == target) return l; else
                if (nums[r] == target) return r; 
                else return -1;
            }
            m = l + ((r-l)/2);
            // check the right and left half (one is sorted) 
            // and determine where is the element
            if (nums[r] > nums[m]) {
                // right array is sorted
                // check if target is there
                if ((nums[r] >= target) && (nums[m] <= target)) {
                    l = m;
                    continue;
                } else {
                    r = m;
                    continue;
                }
            } else {
                if ((nums[m] >= target) && (nums[l] <= target)) {
                    r = m;
                    continue;
                } else {
                    l = m;
                    continue;
                }
            }
        }
    }
}
