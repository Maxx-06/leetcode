// class Solution {
//     public int maximumSum(int[] arr) {
//         int no_del = arr[0];
//         int with_del = -20000000;
//         int max = arr[0];

//         for(int i = 1; i < arr.length; i++) {
//             int temp_no_del = Math.max(no_del + arr[i], arr[i]);
//             with_del = Math.max(with_del + arr[i], no_del);

//             no_del = temp_no_del;

//             max = Math.max(max, Math.max(no_del, with_del));
//         }

//         return max;
//     }
// }

// ======
class Solution {

    public int myDP(int[] arr, int size, int no_del, int with_del, int best) {

        if (size < 0) {
            return best;
        }

        int a = Math.max(arr[size], no_del + arr[size]);

        int b = Math.max(with_del + arr[size], no_del);

        best = Math.max(best, Math.max(a, b));

        return myDP(arr, size - 1, a, b, best);
    }

    public int maximumSum(int[] arr) {

        int n = arr.length;

        return myDP(
                arr,
                n - 2,
                arr[n - 1],
                -1_000_000_000,
                arr[n - 1]);
    }
}