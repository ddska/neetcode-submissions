class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);
        int r1 = rob(nums, 0, nums.length - 1);
        int r2 = rob(nums, 1, nums.length - 1);

        return Math.max(r1, r2);
    }

    public int rob(int[] nums, int start, int length) {
        if (length == 1) return nums[start];
        if (length == 2) return Math.max(nums[start], nums[start + 1]);

        int[] mem = new int[length];
        mem[0] = nums[start];
        mem[1] = Math.max(nums[start], nums[start + 1]);
        for (int i = 2; i < length; i++) {
            mem[i] = Math.max(nums[start + i] + mem[i-2], mem[i-1]);

        }

        return mem[mem.length - 1];
    }
}
