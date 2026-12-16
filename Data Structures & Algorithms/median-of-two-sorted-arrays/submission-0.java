class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int size1 = nums1.length;
        int size2 = nums2.length;
        boolean odd = (size1 + size2) % 2 != 0;
        int mIndex = (size1 + size2) / 2;

        int i1 = 0;
        int i2 = 0;
        int m1 = 0, m2 = 0;
        for (int i = 0; i < mIndex + 1; i++) {
            m2 = m1;
            if (i1 < size1 && i2 < size2) {
                if (nums1[i1] > nums2[i2]) {
                    m1 = nums2[i2];
                    i2++;
                } else {
                    m1 = nums1[i1];
                    i1++;
                }
            } else {
                if (i1 >= size1) {
                    m1 = nums2[i2];
                    i2++;
                } else {
                    m1 = nums1[i1];
                    i1++;
                }
            }
        }
        if (odd) {
            return m1;
        } else {
            return (double)((m1 + m2) / 2.0);
        }
    }
}
