class Solution {
    public boolean isPossible(int[] books, int target, int maxPage){
        int student = 1;
        int pages = 0;

        for(int book : books){

            if(pages + book <= maxPage){
                pages += book;
            }else {
                pages = book;
                student++;
            }

            if(student > target){
                return false;
            }
        }
        return true;
    }
    public int splitArray(int[] nums, int k) {
        if(k > nums.length) return -1;


        int low = -1;
        int high = 0;
        for(int x : nums){
            if(x > low) low = x;
            high += x;
        }
        int ans = -1;
        while(low <= high){
            int mid = low + (high - low)/2;

            if(isPossible(nums,k,mid)){
                ans = mid;
                high = mid - 1;
            }else {
                low = mid + 1;
            }
        }

        return ans;
    }
}