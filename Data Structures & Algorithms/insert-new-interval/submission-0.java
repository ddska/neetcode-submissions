class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        // use binary search to find insert point;
        if (intervals.length == 0) {
            return new int[][] {newInterval};
        }

        int size = intervals.length;

        int start = 0;
        int end = size - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (newInterval[0] > intervals[mid][0]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < start; i++) {
            list.add(intervals[i]);
        }
        list.add(newInterval);
        for (int i = start; i < size; i++) {
            list.add(intervals[i]);
        }
        //merge
        List<int[]> merged = new ArrayList<>();
        for (int[] interval : list) {
            if (merged.isEmpty() || merged.getLast()[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.getLast()[1] = Math.max(merged.getLast()[1], interval[1]);
            }
        }

        return merged.toArray(new int[0][]);
    }
}
