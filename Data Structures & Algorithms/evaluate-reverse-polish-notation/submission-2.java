class Solution {
    public int evalRPN(String[] tokens) {
        Set<String> ops = new HashSet<>();
        ops.add("+");
        ops.add("-");
        ops.add("*");
        ops.add("/");
        Deque<Integer> stack = new ArrayDeque<>();
        for (String t: tokens) {
            if (!ops.contains(t)) {
                //number
                int n = Integer.valueOf(t);
                stack.push(n);
            } else {
                //operand
                int v2 = stack.pop();
                int v1 = stack.pop();
                int res = switch (t) {
                    case "+" -> v1 + v2;
                    case "-" -> v1 - v2;
                    case "*" -> v1 * v2;
                    case "/" -> v1 / v2;
                    default -> throw new IllegalArgumentException();
                };
                stack.push(res);
            }
        }
        return stack.pop();
    }
}
