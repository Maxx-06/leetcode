
import java.util.*;

class Solution {

    public int[] intersection(int[] nums1, int[] nums2) {

        HashMap<Integer, Boolean> map = new HashMap<>();

        ArrayList<Integer> result = new ArrayList<>();

        // Store nums1 elements
        for (int num : nums1) {
            map.put(num, true);
        }

        // Search nums2 elements
        for (int num : nums2) {

            if (map.containsKey(num)) {

                if (!result.contains(num)) {
                    result.add(num);
                }
            }
        }

        return result.stream()
                     .mapToInt(Integer::intValue)
                     .toArray();
    }
}
