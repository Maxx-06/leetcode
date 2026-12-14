class Solution {
    public boolean canEatAllPiles(int[] piles, int mid, int hours){
        long res = 0;

        for(int x : piles){
            res += x/mid;

            if(x % mid != 0){
                res++;
            }
        }
        return res<=hours;
    }
    public int minEatingSpeed(int[] piles, int hours) {
        int l = 1;
        int h = Integer.MIN_VALUE;

        for (int pile : piles) {
            h = Math.max(h, pile);
        }


        while(l <= h){
            int mid = l + (h-l)/2;
            if(canEatAllPiles(piles,mid, hours)){
                h = mid-1;
            }else {
                l = mid+ 1;
            }
        }

        return l;
    }
}