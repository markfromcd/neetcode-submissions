class Solution { //Still 2 pointers
    public int maxProfit(int[] prices) {
        int l = 0, r = 1;
        int max = 0;
        while (r < prices.length) {
            if (prices[l] < prices[r]) {
                max = Math.max(max, prices[r] - prices[l]);
                r++;
            } else {
                l = r;
                r++;
            }
        } 
        return max;
    }
}
