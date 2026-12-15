class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        //find row
        int l = 0;
        int r = rows - 1;
        int row = -1;
        while (l <= r) {
            int m = l + ((r - l) / 2);
            if (target >= matrix[m][0] && target <= matrix[m][cols - 1]) {
                row = m;
                break;
            }
            if (target > matrix[m][cols - 1]) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        if (row == -1) return false;
        l = 0;
        r = cols - 1;
        while (l <= r) {
            int m = l + ((r - l) / 2);
            if (target == matrix[row][m]) {
                return true;
            }
            if (target > matrix[row][m]) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return false;
    }
}
