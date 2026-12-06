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

            int freqA = freq.get(a);
            int freqB = freq.get(b);

            if (freqA == freqB) {
                return Integer.compare(b, a);
            }

            return Integer.compare(freqA, freqB);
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