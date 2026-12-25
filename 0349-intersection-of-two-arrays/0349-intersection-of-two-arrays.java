
import java.util.*;

class Solution {

    public int[] intersection(int[] nums1, int[] nums2) {

        Arrays.sort(nums1);

        ArrayList<Integer> result = new ArrayList<>();

        for (int target : nums2) {

            if (binarySearch(nums1, target)) {

                if (!result.contains(target)) {
                    result.add(target);
                }
            }
        }

        return result.stream()
                     .mapToInt(Integer::intValue)
                     .toArray();
    }

    public boolean binarySearch(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return true;
            }
            else if (arr[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return false;
    }
}
