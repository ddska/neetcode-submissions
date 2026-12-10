class Solution {
    record Coord(int r, int c) {}
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        Set<Coord> atl = new HashSet<>();
        Set<Coord> pac = new HashSet<>();
        int rows = heights.length;
        int cols = heights[0].length;
        for (int i = 0; i < cols; i++) {
            int r = 0;
            int c = i;
            
            dfs(heights, pac, r, c);

            r = rows - 1;
            dfs(heights, atl, r, c);
        }

        for (int i = 0; i < rows; i++) {
            int r = i;
            int c = 0;
            
            dfs(heights, pac, r, c);

            c = cols - 1;
            dfs(heights, atl, r, c);
        }
        atl.retainAll(pac);
        List<List<Integer>> result = new ArrayList<>();
        for (Coord c: atl) {
            result.add(new ArrayList<>(List.of(c.r, c.c)));
        }
        return result;
    }

    private void dfs(int[][] heights, Set<Coord> set, int r, int c) {
        if (set.contains(new Coord(r, c))) return;
        set.add(new Coord(r, c));
        int dirs[][] = new int[][] {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int rows = heights.length;
        int cols = heights[0].length;
        for (int[] dir: dirs) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            if ((nr >= 0) &&
                (nr < rows) &&
                (nc >= 0) &&
                (nc < cols) &&
                (heights[nr][nc] >= heights[r][c]) &&
                (!set.contains(new Coord(nr, nc)))) {
                dfs(heights, set, nr, nc);
                set.add(new Coord(nr, nc));
            }
        }
        
    }
}
