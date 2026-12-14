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
    public boolean canAttendMeetings(List<Interval> intervals) {
        if (intervals.size() <= 1) return true;
        intervals.sort(Comparator.comparingInt(a -> a.start));
        int prevEnd = intervals.get(0).end;
        for (int i = 1; i < intervals.size(); i++) {
            Interval in = intervals.get(i);
            if (in.start < prevEnd) return false;
            else prevEnd = in.end;
        }
        return true;
    }
}
