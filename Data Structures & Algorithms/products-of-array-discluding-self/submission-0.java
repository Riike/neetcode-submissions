class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        int prefixSum = 1;
        for (int i = 0; i < nums.length; i++) {
            res[i] = prefixSum;
            prefixSum *= nums[i];
        }

        int postfixSum = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            res[i] *= postfixSum;
            postfixSum *= nums[i];
        }

        return res;
    }
}