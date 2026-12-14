/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.size() <= 1) return intervals.size();
        intervals.sort(Comparator.comparingInt(a -> a.start));
        int res = 1;
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (Interval i: intervals) {
            if (!minHeap.isEmpty()) {
                int prevEnd = minHeap.peek();
                if (prevEnd <= i.start) {
                    minHeap.poll();
                }
            }
            minHeap.offer(i.end);
        }
        return minHeap.size();
    }
}
