class TimeMap {

    private Map<String, NavigableMap<Integer, String>> map = new HashMap<>();
    public TimeMap() {
        
    }
    
    public void set(String key, String value, int timestamp) {
        
        NavigableMap<Integer, String> m = map.get(key);
        if (m == null) {
            m = new TreeMap<>();
            map.put(key, m);
        }
        m.put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        NavigableMap<Integer, String> m = map.get(key);
        if (m == null) return "";
        Integer ts = m.floorKey(timestamp);
        if (ts != null) {
            return m.get(ts);
        }
        return "";
    }
}
