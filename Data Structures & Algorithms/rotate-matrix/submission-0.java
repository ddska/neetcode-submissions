class Solution {
    public void rotate(int[][] matrix) {
        int size = matrix.length;
        if (size <= 1) return;
        int l = 0;
        int r = size - 1;

        while (l < r) {
            for (int i = 0; i < r - l; i++) {
                int top = l;
                int bottom = r;
                //top left
                int topLeft = matrix[top][l + i];

                //bottom Left
                matrix[top][l + i] = matrix[bottom - i][l];

                //bottom right
                matrix[bottom - i][l] = matrix[bottom][r - i];
                
                //top right
                matrix[bottom][r - i] = matrix[top + i][r];
                matrix[top + i][r] = topLeft;
            }
            r--;
            l++;
        }


    }
}
