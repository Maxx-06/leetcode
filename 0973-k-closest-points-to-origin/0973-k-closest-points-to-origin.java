// import java.util.PriorityQueue;

// class Solution {
//     public int[][] kClosest(int[][] points, int K) {

//         PriorityQueue<int[]> pq = new PriorityQueue<>(
//             (p1, p2) -> Long.compare(
//                 (long) p2[0] * p2[0] + (long) p2[1] * p2[1],
//                 (long) p1[0] * p1[0] + (long) p1[1] * p1[1]
//             )
//         );

//         for (int[] p : points) {
//             pq.offer(p);

//             if (pq.size() > K) {
//                 pq.poll();
//             }
//         }

//         int[][] res = new int[K][2];

//         while (K > 0) {
//             res[--K] = pq.poll();
//         }

//         return res;
//     }
// }


class Solution {

    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) ->
                originSquaredDistance(b) - originSquaredDistance(a)
        );

        for (int[] point : points) {
            maxHeap.offer(point);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll();
        }

        return result;
    }

    public int originSquaredDistance(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }

}