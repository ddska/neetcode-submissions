class Solution {
    record Coords(int x, int y) {}
    String wrd;

    public boolean exist(char[][] board, String word) {
        wrd = word;
        boolean[][] used = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, used, new Coords(i, j), 0)) return true;
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, boolean[][] used, Coords coord, int i) {
        char c = board[coord.x][coord.y];

        if (c == wrd.charAt(i)) {
            if (wrd.length() -1 == i) return true;
            used[coord.x][coord.y] = true;
            List<Coords> nxtCoords = getNextCoordsForWord(board.length, board[0].length, used, coord.x, coord.y);
            for (Coords crd: nxtCoords) {
                if (dfs(board, used, crd, i + 1)) return true;
            }
            used[coord.x][coord.y] = false;
            
        } 
            
        return false;
    }

    private List<Coords> getNextCoordsForWord(int sizeX, int sizeY, boolean[][] used, int x, int y) {
        List<Coords> result = new ArrayList<>();
        Coords c;
        if (x > 0) {
            c = new Coords(x - 1, y);
            if (!used[c.x][c.y]) {
                result.add(c);

            }
        }
        if (x < sizeX - 1) {
            c = new Coords(x + 1, y);
            if (!used[c.x][c.y]) {
                result.add(c);
            }
        }
        if (y > 0) {
            c = new Coords(x, y - 1);
            if (!used[c.x][c.y]) {
                result.add(c);
            }
        }
        if (y < sizeY - 1) {
            c = new Coords(x, y + 1);
            if (!used[c.x][c.y]) {
                result.add(c);
            }
        }
        return result;
    }
}
