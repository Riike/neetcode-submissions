class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> store = new HashSet<>();
        for (int num : nums) {
            store.add(num);
        }

        int max = 0;
        int l = 0;
        for (int num : nums) {
            // sart countign at the satrt of a sequence (no previous value)
            if (!store.contains(num - 1)) {
                int curr = num;
                int count = 0;

                while (store.contains(curr)) {
                    count++;
                    curr++;
                }
                max = Integer.max(count, max);
            }
        }
        return max;
    }
}
