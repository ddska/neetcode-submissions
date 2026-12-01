class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            count.put(nums[i], count.getOrDefault(nums[i], 0) + 1);
        }
        record Entry(int value, int count) {};
        PriorityQueue<Entry> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.count(), a.count()));
        for (Map.Entry<Integer, Integer> mapEntry: count.entrySet()) {
            maxHeap.offer(new Entry(mapEntry.getKey(), mapEntry.getValue()));
        }
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll().value();
        }
        return result;
    }
}
