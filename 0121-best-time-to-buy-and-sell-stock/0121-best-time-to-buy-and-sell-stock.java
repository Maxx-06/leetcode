// class Solution {
//     public int maxProfit(int[] prices) {
//         int min_price = prices[0];
//         int max_profite = 0;
//         for(int i=1; i<prices.length; i++){
//             if (prices[i] < min_price){
//                 min_price = prices[i];
//             }
//             int curr = prices[i] - min_price;
//             if (curr > max_profite) {
//                 max_profite = curr;
//             } 
//         }
//         return max_profite;
//     }
// }

class Solution {
    public int maxProfit(int[] prices) {
        int min_price = prices[0];
        int max_profite = 0;
        for(int i=1; i<prices.length; i++){
        //    int diff = prices[i] - min_price;

           max_profite = Math.max(max_profite, prices[i] - min_price);

           min_price = Math.min(min_price, prices[i]);
           
        }
        return max_profite;
    }
}