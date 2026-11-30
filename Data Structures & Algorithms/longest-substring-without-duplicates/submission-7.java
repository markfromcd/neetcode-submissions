class Solution { //Tn = n, Sn = n (m)
    public int lengthOfLongestSubstring(String s) {
        int l = 0, max = 0;
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            while (set.contains(s.charAt(i))) {
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(i));
            max = Math.max(max, i - l + 1);
        }
        return max;
    }
}
