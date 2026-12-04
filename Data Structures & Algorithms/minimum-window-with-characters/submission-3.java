class Solution {//2 HashMap, one target, one dynamic, dynamic one can have more numbers of each value than target.
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";
        Map<Character, Integer> target = new HashMap<>();
        Map<Character, Integer> check = new HashMap<>();
        int min = Integer.MAX_VALUE;
        int l = 0, lr = 0, rr = 0;
        for (char c: t.toCharArray()) {
            target.put(c, target.getOrDefault(c, 0) + 1);
        }
        int have = 0, need = target.size();
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            check.put(c, check.getOrDefault(c, 0) + 1);
            if (target.containsKey(c) && check.get(c).equals(target.get(c))) {
                have++;
            }
            while (have == need) {
                if (r - l + 1 < min) {
                    min = r - l + 1;
                    lr = l;
                    rr = r;
                }
                char lChar = s.charAt(l);
                check.put(lChar, check.get(lChar) - 1);
                if (target.containsKey(lChar) && check.get(lChar) < target.get(lChar)) {
                    have--;
                }
                l++;
            }
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(lr, rr + 1);
    }

    // private boolean valid(Map<Character, Integer> target, Map<Character, Integer> check) {
    //     for (Character c: target.keySet()) {
    //         if ((check.getOrDefault(c, 0) - target.get(c)) < 0) return false;
    //     }
    //     return true;
    // }
}
