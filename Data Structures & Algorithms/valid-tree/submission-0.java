class Solution {
    record Node(int val, int parent) {}
    public boolean validTree(int n, int[][] edges) {
        if (edges.length > n - 1) return false;
        // check connectivity
        // check no cycles
        boolean[] visited = new boolean[n];
        int visitCount = 0;
        boolean[][] adj = new boolean[n][n];
        for (int[] edge: edges) {
            adj[edge[0]][edge[1]] = true;
            adj[edge[1]][edge[0]] = true;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(new Node(0, 0));
        while (!q.isEmpty()) {
            Node node = q.poll();
            int cur = node.val;
            int parent = node.parent;
            visited[cur] = true;
            visitCount++;
            for (int i = 0; i < n; i++) {
                //go check adjacent nodes
                if (i == cur || i == parent) continue;
                if (adj[cur][i]) {
                    if (visited[i]) return false;
                    q.add(new Node(i, cur));
                }
            }
        }
        return visitCount == n;
    }
}
