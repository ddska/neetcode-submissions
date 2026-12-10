/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    private Map<Integer, Node> visited = new HashMap<>();
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        if (node.neighbors == null || node.neighbors.isEmpty()) return new Node(node.val);
        Node res = new Node(node.val);
        visited.put(node.val, res);
        for (Node n: node.neighbors) {
            if (!visited.containsKey(n.val)) {
                Node copy = cloneGraph(n);
                res.neighbors.add(copy);
            } else {
                res.neighbors.add(visited.get(n.val));
            }
        }
        return res;
    }

}