class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        
        Map<Character, Integer> m = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            m.put(c, m.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> m2 = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char c = s2.charAt(i);
            m2.put(c, m2.getOrDefault(c, 0) + 1);
        }
        
        for (int i = 0; i < s2.length() - s1.length(); i++) {
            if (m.equals(m2)) return true;
            char c = s2.charAt(i);
            int cnt = m2.get(c);
            if (cnt > 1) {
                m2.put(c, m2.get(c) - 1);
            } else {
                m2.remove(c);
            }
            m2.put(s2.charAt(i + s1.length()), m2.getOrDefault(s2.charAt(i + s1.length()), 0) + 1);
        }
        if (m.equals(m2)) return true;
        return false;
    }

}
