class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) return intervals;
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> list = new ArrayList<>();
        for (int[] interval: intervals) {
            if (list.isEmpty() ||
                list.getLast()[1] < interval[0]) {
                list.add(interval);
            } else {
                int[] last = list.getLast();
                last[0] = Math.min(last[0], interval[0]);
                last[1] = Math.max(last[1], interval[1]);
            }
        }

        return list.toArray(new int[0][]);
    }
}
