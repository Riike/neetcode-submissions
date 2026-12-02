class Solution {
    public int maxArea(int[] heights) {
        int L = 0;
        int R = heights.length - 1;
        int max = 0;
        while (L < R) {
            int amount = Math.min(heights[R], heights[L]) * (R - L);
            max = Math.max(amount, max);

            if (heights[R] > heights[L]) {
                L++;
            } else {
                R--;
            }
        }
        return max;
    }
}
