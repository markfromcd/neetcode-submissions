class Solution {
    public int characterReplacement(String s, int k) {
        // Key k >= r - l + 1 - maxFrequency = maxLen - maxFrequency
        Map<Character, Integer> map = new HashMap<>();
        int l = 0;
        int maxFreq = 0;
        int maxLen = 0;
        for (int r = 0; r < s.length(); r++) {
            int num = map.getOrDefault(s.charAt(r), 0) + 1;
            maxFreq = Math.max(maxFreq, num);
            map.put(s.charAt(r), num);
            if (r - l + 1 - maxFreq > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);
        }
        return maxLen;
    }
}
