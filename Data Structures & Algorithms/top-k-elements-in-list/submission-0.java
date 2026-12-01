class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int n : nums) freq.put(n, freq.getOrDefault(n, 0) + 1);

        PriorityQueue<Integer> q = new PriorityQueue<>((a, b) -> freq.get(a) - freq.get(b));

        for (int n : freq.keySet()) {
            q.offer(n);
            if (q.size() > k) {
                q.poll();
            }
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = q.poll();
        }
        return result;
    }
}