class Solution {
    record Coord(int r, int c) {};
    //BFS
    public int numIslands(char[][] grid) {
        int res = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int[][] dirs = new int[][] {{0, -1}, {0, 1}, {-1, 0}, {1, 0} };
        Deque<Coord> coords = new ArrayDeque<>();
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if ((grid[r][c] == '1') && !visited[r][c]) {
                    res++;
                    visited[r][c] = true;
                    coords.add(new Coord(r, c));
                    while (!coords.isEmpty()) {
                        Coord crd = coords.poll();
                        for (int[] dir: dirs) {
                            int nr = crd.r + dir[0];
                            int nc = crd.c + dir[1];
                            if ((nr >= 0) &&
                                (nr < rows) &&
                                (nc >= 0) &&
                                (nc < cols) &&
                                !visited[nr][nc] &&
                                (grid[nr][nc] == '1')) {
                                    visited[nr][nc] = true;
                                    coords.add(new Coord(nr, nc));
                            }
                        }
                    }
                }
            }
        }
        return res;
    }

}
