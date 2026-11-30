class Solution { // We anyway need to check if it contains same characters so we must need at least a hash set.
    public int lengthOfLongestSubstring(String s) {
        int l = 0, r = 1;
        int max = 1;
        Map<Character, Integer> set = new HashMap<>();
        if (s.length() == 0) return 0;
        set.put(s.charAt(l), l);
        while (r < s.length()) {
            if (set.containsKey(s.charAt(r))) {
                l = Math.max(l, set.get(s.charAt(r)) + 1);
            }
            max = Math.max(max, r - l + 1);
            set.put(s.charAt(r), r);
            r++;
        }
        return max;
    }
}
