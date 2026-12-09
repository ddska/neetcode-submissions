class Solution {
    //DFS
    public int numIslands(char[][] grid) {
        int res = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if ((grid[r][c] == '1') && !visited[r][c]) {
                    res++;
                    visited[r][c] = true;
                    dfs(grid, visited, r, c);
                }
            }
        }
        return res;
    }
    private void dfs(char[][] grid, boolean[][] visited, int r, int c) {
        //for every adjacent cell run bfs
        int[][] dirs = new int[][] {{0, -1}, {0, 1}, {-1, 0}, {1, 0} };
        int rows = grid.length;
        int cols = grid[0].length;
        for (int[] dir: dirs) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            if ((nr >= 0) &&
                (nr < rows) &&
                (nc >= 0) &&
                (nc < cols) &&
                !visited[nr][nc] &&
                (grid[nr][nc] == '1')) {
                    visited[nr][nc] = true;
                    dfs(grid, visited, nr, nc);
            }
        }
    }
}
