class Solution {
    public int LBS(int[] nums, int low, int high, int target) {
        if (low > high)
            return low;
        int mid = (low + high) / 2;

        if (nums[mid] == target) {
            return mid;
        } else if (nums[mid] < target) {
            return LBS(nums, mid + 1, high, target);
        } else {
            return LBS(nums, low, mid - 1, target);
        }
    }

    public int searchInsert(int[] nums, int target) {
        return LBS(nums, 0, nums.length - 1, target);
    }
}