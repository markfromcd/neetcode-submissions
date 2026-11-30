class Solution { // We can use another way, it's like dynamic programming
    public int maxProfit(int[] prices) {//Tn = n, Sn = 1
        int minPrice = prices[0];
        int max = 0;
        for (int price: prices) {
            max = Math.max(max, price - minPrice);
            minPrice = Math.min(minPrice, price);
        }
        return max;
    }
}
