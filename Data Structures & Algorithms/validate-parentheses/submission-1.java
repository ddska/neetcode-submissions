class Solution {
    public boolean isValid(String s) {
        if (s.length() % 2 == 1) return false;
        String open = "({[";
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (open.contains(String.valueOf(c))) {
                stack.push(c);
            } else {
                if (stack.size() == 0) return false;
                char p = stack.pop();
                char match = switch(c) {
                    case ')' -> '(';
                    case '}' -> '{';
                    case ']' -> '[';
                    default -> throw new IllegalArgumentException();
                };
                if (match != p) return false;
            }
        }
        if (stack.size() > 0) return false;
        return true;
    }
}
