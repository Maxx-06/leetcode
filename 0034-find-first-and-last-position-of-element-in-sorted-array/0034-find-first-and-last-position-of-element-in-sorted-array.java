// class Solution {
//     public int UBS(int[] nums, int low, int high, int upperBound, int target) {
//         if (low > high)
//             return upperBound;
//         int mid = low + (high - low) / 2;

//         if (nums[mid] == target) {
//             upperBound = mid;
//             return UBS(nums, mid + 1, high, upperBound, target);
//         } else if (nums[mid] < target) {
//             return UBS(nums, mid + 1, high, upperBound, target);
//         } else {
//             return UBS(nums, low, mid - 1, upperBound, target);
//         }
//     }

//     public int LBS(int[] nums, int low, int high, int lowerBound, int target) {
//         if (low > high)
//             return lowerBound;
//         int mid = low + (high - low) / 2;

//         if (nums[mid] == target) {
//             lowerBound = mid;
//             return LBS(nums, low, mid - 1, lowerBound, target);
//         } else if (nums[mid] < target) {
//             return LBS(nums, mid + 1, high, lowerBound, target);
//         } else {
//             return LBS(nums, low, mid - 1, lowerBound, target);
//         }
//     }

//     public int[] searchRange(int[] nums, int target) {
//         if (nums.length == 0)
//             return new int[] { -1, -1 };
//         int n = nums.length - 1;

//         int lowerBound = nums.length - 1;
//         int upperBound = 0;
//         lowerBound = LBS(nums, 0, n, lowerBound, target);
//         upperBound = UBS(nums, 0, n, upperBound, target);
//         if (lowerBound > upperBound) {
//             return new int[] { -1, -1 };
//         }
//         return new int[] { lowerBound, upperBound };
//     }
// }

class Solution {

    // Find the first occurrence
    public int LBS(int[] nums, int low, int high, int lowerBound, int target) {

        if (low > high)
            return lowerBound;

        int mid = low + (high - low) / 2;

        if (nums[mid] == target) {
            lowerBound = mid;
            return LBS(nums, low, mid - 1, lowerBound, target);

        } else if (nums[mid] < target) {
            return LBS(nums, mid + 1, high, lowerBound, target);

        } else {
            return LBS(nums, low, mid - 1, lowerBound, target);
        }
    }

    // Find the last occurrence
    public int UBS(int[] nums, int low, int high, int upperBound, int target) {

        if (low > high)
            return upperBound;

        int mid = low + (high - low) / 2;

        if (nums[mid] == target) {
            upperBound = mid;
            return UBS(nums, mid + 1, high, upperBound, target);

        } else if (nums[mid] < target) {
            return UBS(nums, mid + 1, high, upperBound, target);

        } else {
            return UBS(nums, low, mid - 1, upperBound, target);
        }
    }

    public int[] searchRange(int[] nums, int target) {

        if (nums.length == 0)
            return new int[]{-1, -1};

        int lowerBound = LBS(nums, 0, nums.length - 1, -1, target);
        int upperBound = UBS(nums, 0, nums.length - 1, -1, target);

        if (lowerBound == -1 || upperBound == -1)
            return new int[]{-1, -1};

        return new int[]{lowerBound, upperBound};
    }
}