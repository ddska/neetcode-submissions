class Solution {
    public String minWindow(String s, String t) {
        if (t.length() == 0) return "";
        Map<Character, Integer> countS = new HashMap<>();
        Map<Character, Integer> countT = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i), 0) + 1);
        }

        int l = 0;
        int have = 0;
        int need = countT.size();
        int resR = -1;
        int resL = -1;
        int resLen = Integer.MAX_VALUE;
        for (int r = 0; r < s.length(); r++) {
            Character c = s.charAt(r);
            countS.put(c, countS.getOrDefault(c, 0) + 1);
            Integer cntT = countT.get(c);

            if ((cntT != null) && (cntT.equals( countS.get(c)))) {
                have += 1;
            }
            while (have == need) {
                if (resLen > (r - l)) {
                    resLen = r - l;
                    resL = l;
                    resR = r;
                }
                countS.put(s.charAt(l), countS.get(s.charAt(l)) - 1);
                Integer cntL = countT.get(s.charAt(l));
                if ((cntL != null) && (countS.get(s.charAt(l)) < cntL)) {
                    have--;
                }
                l++;
            }
            
        }
        if ((resL > -1) && (resR > -1)) {
            return s.substring(resL, resR + 1);
        } else {
            return "";
        }
    }
}
