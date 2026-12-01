class Solution {//The constraint is - K >= (r - l + 1)-mostFre
        //Tn = n, Sn = m or 1. Not greater than 26.
    public int characterReplacement(String s, int k) {
        // HashMap to map character and number? Use Math.max to find the most frequent one
        Map<Character, Integer> map = new HashMap<>();
        int l = 0;
        int max = 0;
        int maxLen = 0;
        for (int r = 0; r < s.length(); r++) {
            int num = map.getOrDefault(s.charAt(r), 0) + 1;
            max = Math.max(max, num);
            map.put(s.charAt(r), num);
            if (r - l + 1 - max > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);
        }
        return maxLen;
    }
}
