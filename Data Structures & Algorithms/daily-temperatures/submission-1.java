class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int k = i + 1;
            while (k < temperatures.length && temperatures[k] <= temperatures[i]) {
                k++;
            }
            if (k < temperatures.length) {
                result[i] = k - i;
            }
        }
        return result;
    }
}
