class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for (int[] prerq: prerequisites) {
            int crs = prerq[0];
            int pre = prerq[1];
            adj.get(crs).add(pre);
            indegree[pre]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        int finished = 0;
        while (!q.isEmpty()) {
            int c = q.poll();
            finished++;
            for (int nei: adj.get(c)) {
                indegree[nei]--;
                if (indegree[nei] == 0) {
                   q.add(nei);
                }
            }
        }
        return (finished == numCourses);
    }
}
