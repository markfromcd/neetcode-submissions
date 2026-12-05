class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) { // Tn = n, Sn = n
        int n = nums.length - k + 1;
        int[] ans = new int[n];
        Deque<Integer> dq = new ArrayDeque<>();
        int l = 0, r = 0;
        while (r < nums.length) {
            while (!dq.isEmpty() && nums[dq.peekLast()] < nums[r]) {
                dq.pollLast();
            }
            dq.offerLast(r);

            if (l > dq.peekFirst()) {
                dq.pollFirst();
            }

            if (r + 1 >= k) { // which means, after k numbers, it must return every cicle
                ans[l] = nums[dq.peekFirst()];
                l++;
            }
            r++;
        }
        return ans;
    }
}
