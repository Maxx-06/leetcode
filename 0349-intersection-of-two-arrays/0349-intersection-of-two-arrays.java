
// import java.util.*;

// class Solution {

//     public int[] intersection(int[] nums1, int[] nums2) {

//         HashMap<Integer, Boolean> map = new HashMap<>();

//         ArrayList<Integer> result = new ArrayList<>();

//         // Store nums1 elements
//         for (int num : nums1) {
//             map.put(num, true);
//         }

//         // Search nums2 elements
//         for (int num : nums2) {

//             if (map.containsKey(num)) {

//                 if (!result.contains(num)) {
//                     result.add(num);
//                 }
//             }
//         }

//         return result.stream()
//                      .mapToInt(Integer::intValue)
//                      .toArray();
//     }
// }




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
