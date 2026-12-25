class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int trapWater = 0;
        int[] leftMax = new int[n], rightMax = new int[n];

        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) 
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);

        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--)
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);

        for (int i = 0; i < n; i++) {
            trapWater += Math.min(leftMax[i], rightMax[i]) - height[i];
        }

        return trapWater;
    }
}
