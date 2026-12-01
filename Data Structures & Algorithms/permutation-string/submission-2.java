class Solution {//HashMap- use array to replace, and sliding window
    public boolean checkInclusion(String s1, String s2) { //Sn = 1, Tn = m+n (longer one, so n)
        if (s1.length() > s2.length()) return false;
        int[] ans = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            ans[s1.charAt(i) - 'a']++;
        }
        int l = 0;
        int[] check = new int[26];
        for (int r = 0; r < s2.length(); r++) {
            check[s2.charAt(r) - 'a']++;
            if (r - l + 1 > s1.length()) {
                check[s2.charAt(l) - 'a']--;
                l++;
            }
            if (Arrays.equals(ans, check)) return true;
        }
        return false;
    }
}
