class Solution {
    record Day(int temp, int i) {}

    public int[] dailyTemperatures(int[] temperatures) {
        int size = temperatures.length;
        int[] res = new int[size];
        Deque<Day> s = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            while (!s.isEmpty()) {
                Day d = s.peek();
                if (d.temp < temperatures[i] && d.i < i) {
                    res[d.i] = i - d.i;
                    s.pop();
                } else {
                    break;
                }
                
            }
            s.push(new Day(temperatures[i], i));
        }
        return res;
    }
}
