class Solution {
    public int pivotIndex(int[] nums) {

        int sum = 0;
        for (int x : nums) {
            sum += x;
        }

        int cs = 0;

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {

            int rightSum = sum - leftSum - nums[i];
            if (leftSum == rightSum)
                return i;

            // cs += nums[i];
            leftSum += nums[i];
        }
        return -1;
    }
}

// class Solution {
//     public int pivotIndex(int[] nums) {
//         int sum = 0;

//         for(int i=0; i<nums.length; i++) {
//             sum += nums[i];
//             nums[i] = sum;
//         }
//         int leftSum = 0;
//         int n = nums.length;

//         for(int i=0; i < n ; i++) {
//             if(sum - nums[i] == leftSum) {
//                 return i;
//             } 
//             leftSum = nums[i];
//         }

//         return -1;
//     }
// }

/*
class Solution {
    public int pivotIndex(int[] nums) {
        int sum=0;
        for(int x:nums) sum+=x;
        int leftSum=0;
        for(int i=0;i<nums.length;i++){
            int rightSum=sum-nums[i]-leftSum;
            if(rightSum==leftSum) return i;
            leftSum+=nums[i];
        }
        return -1;
    }
}
*/