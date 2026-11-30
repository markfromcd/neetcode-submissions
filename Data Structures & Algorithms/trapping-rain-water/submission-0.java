class Solution {//So we need to find each position's Prefix maximum and Suffix maximum
    public int trap(int[] height) { // Tn = n, Sn = 1.
        int leftMax = height[0], rightMax = height[height.length - 1];
        int left = 0, right = height.length - 1;
        int s = 0;
        while (left < right) {
            if (leftMax <= rightMax) {
                s += leftMax - height[left];
                left++;
                leftMax = Math.max(leftMax, height[left]);
            } else {
                s += rightMax - height[right];
                right--;
                rightMax = Math.max(rightMax, height[right]);
            }
        }
        return s;
    }
}
