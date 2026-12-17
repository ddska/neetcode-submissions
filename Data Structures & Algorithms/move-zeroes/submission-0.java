class Solution {
    public void moveZeroes(int[] nums) {
        int nz = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                if (nz < i) {
                    int tmp = nums[i];
                    nums[i] = nums[nz];
                    nums[nz] = tmp;
                    nz++;
                } else {
                    nz++;
                }  
            }
        }
    }
}