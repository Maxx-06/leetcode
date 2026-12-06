import java.util.*;

class Solution {
    public int[] frequencySort(int[] nums) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        // Count frequency
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Min Heap with custom comparator
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            if (!freq.get(a).equals(freq.get(b))) {
                return freq.get(a) - freq.get(b);
            }
            return b - a;
        });

        // Insert unique elements
        for (int num : freq.keySet()) {
            pq.offer(num);
        }

        // Build result
        int[] res = new int[nums.length];
        int i = 0;

        while (!pq.isEmpty()) {
            int num = pq.poll();

            int count = freq.get(num);

            while (count > 0) {
                res[i++] = num;
                count--;
            }
        }

        return res;
    }
}