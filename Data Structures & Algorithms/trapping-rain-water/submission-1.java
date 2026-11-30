class Solution { // Two pointers, Tn = n, Sn = 1.
                // We need to notice that when we try to figure out the S of a position, what we should do is to check the smaller size of the general leftMax and rightMax at the time.
                // We need to resolve the smaller side first and traverse it into the middle.
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = height[0], rightMax = height[right];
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
