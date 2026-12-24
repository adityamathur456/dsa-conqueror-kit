class Solution {
    public int maxArea(int[] heights) {
        int l = 0, r = heights.length - 1;
        int containerMax = 0;

        while (l < r) {
            int area = Math.min(heights[l], heights[r]) * (r - l);
            containerMax = Math.max(containerMax, area);

            if (heights[l] <= heights[r])
                l++;
            else
                r--;
        }

        return containerMax;
    }
}
