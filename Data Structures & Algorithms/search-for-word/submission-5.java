class Solution {
    record Coords(int x, int y) {}
    String wrd;

    public boolean exist(char[][] board, String word) {
        wrd = word;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, new HashSet<>(), new Coords(i, j), 0, new StringBuilder())) return true;
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, Set<Coords> used, Coords coord, int i, StringBuilder found) {
        if (used.size() == board.length * board[0].length) return false;

        char c = board[coord.x][coord.y];

        if (c == wrd.charAt(i)) {
            found.append(c);

            if (wrd.contentEquals(found)) return true;
            used.add(coord);
            List<Coords> nxtCoords = getNextCoordsForWord(board.length, board[0].length, used, coord.x, coord.y);
            for (Coords crd: nxtCoords) {
                if (dfs(board, new HashSet(used), crd, i + 1, new StringBuilder(found))) return true;
            }
            
        } 
            
        return false;
    }

    private List<Coords> getNextCoordsForWord(int sizeX, int sizeY, Set<Coords> used, int x, int y) {
        List<Coords> result = new ArrayList<>();
        Coords c;
        if (x > 0) {
            c = new Coords(x - 1, y);
            if (!used.contains(c)) {
                result.add(c);

            }
        }
        if (x < sizeX - 1) {
            c = new Coords(x + 1, y);
            if (!used.contains(c)) {
                result.add(c);
            }
        }
        if (y > 0) {
            c = new Coords(x, y - 1);
            if (!used.contains(c)) {
                result.add(c);
            }
        }
        if (y < sizeY - 1) {
            c = new Coords(x, y + 1);
            if (!used.contains(c)) {
                result.add(c);
            }
        }
        return result;
    }
}
