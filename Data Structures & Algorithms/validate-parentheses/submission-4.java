class Solution {//map + stack
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');
        for (char c: s.toCharArray()) {
            if (!map.containsKey(c)) {
                stack.push(c);
            } else {
                if (!stack.isEmpty() && stack.peek().equals(map.get(c))) {
                stack.pop();
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
