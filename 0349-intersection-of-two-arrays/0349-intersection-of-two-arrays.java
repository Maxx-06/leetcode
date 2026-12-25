class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] map = new int[1000+1];

        for(int x : nums1){
            map[x] = 1;
        }
        int j=0;
        for(int x : nums2){

            if(map[x] == 1){
                map[x] = 2;
                j++;
            }
        }
    
        int[] arr = new int[j];
        int k = 0;
        for(int i=0; i<map.length; i++){
            if(map[i] == 2){
                arr[k++] = i;
            }
        }
        return arr;
    }
}
// class Solution {
//     public int[] intersection(int[] nums1, int[] nums2) {
//         HashMap<Integer,Integer> hm = new HashMap<>();
//         for(int i=0;i<nums1.length;i++){
//             hm.put(nums1[i],1);
//         }
//         int j=0;
//         for(int i=0;i<nums2.length;i++){
//             if(hm.containsKey(nums2[i]) && hm.get(nums2[i])==1){
//                 j++;
//                 hm.put(nums2[i],2);
//             }
//         }
//         int []arr = new int[j];
//         int k =0;
//         for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
//             if (entry.getValue() == 2) {
//                 arr[k++] = entry.getKey();
//             }
//         }
//         return arr;
//     }
// }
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




// import java.util.*;

// class Solution {

//     public int[] intersection(int[] nums1, int[] nums2) {

//         Arrays.sort(nums1);

//         ArrayList<Integer> result = new ArrayList<>();

//         for (int target : nums2) {

//             if (binarySearch(nums1, target)) {

//                 if (!result.contains(target)) {
//                     result.add(target);
//                 }
//             }
//         }

//         return result.stream()
//                      .mapToInt(Integer::intValue)
//                      .toArray();
//     }

//     public boolean binarySearch(int[] arr, int target) {

//         int low = 0;
//         int high = arr.length - 1;

//         while (low <= high) {

//             int mid = low + (high - low) / 2;

//             if (arr[mid] == target) {
//                 return true;
//             }
//             else if (arr[mid] < target) {
//                 low = mid + 1;
//             }
//             else {
//                 high = mid - 1;
//             }
//         }

//         return false;
//     }
// }



// import java.util.*;

// class Solution {
//     public int[] intersection(int[] nums1, int[] nums2) {

//         Arrays.sort(nums1);
//         Arrays.sort(nums2);

//         ArrayList<Integer> result = new ArrayList<>();

//         int i = 0;
//         int j = 0;

//         while (i < nums1.length && j < nums2.length) {

//             if (nums1[i] == nums2[j]) {

//                 if (result.isEmpty() ||
//                     result.get(result.size() - 1) != nums1[i]) {

//                     result.add(nums1[i]);
//                 }

//                 i++;
//                 j++;

//             } else if (nums1[i] < nums2[j]) {

//                 i++;

//             } else {

//                 j++;
//             }
//         }

//         return result.stream()
//                      .mapToInt(Integer::intValue)
//                      .toArray();
//     }
// }
