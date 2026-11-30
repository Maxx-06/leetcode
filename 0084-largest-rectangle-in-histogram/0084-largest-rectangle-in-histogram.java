class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> s = new Stack<>();

        //for smaller element at left of curr element 

        for(int i=0; i<n; i++) {

            while( !s.isEmpty() && heights[s.peek()] >= heights[i]){
                s.pop();
            }

            if( s.isEmpty()) {
                left[i] = -1;
            } else {
                left[i] = s.peek();
            }

            s.push(i);
        }

        s.clear();
        //for smaller element at left of curr element 
        for(int i=n-1; i>=0; i--) {

            while( !s.isEmpty() && heights[s.peek()] >= heights[i]){
                s.pop();
            }

            if( s.isEmpty()) {
                right[i] = n;
            } else {
                right[i] = s.peek();
            }

            s.push(i);
        }

        int max = 0;
        int width;
        int area;
        for(int i=0; i<n; i++) {
            width = right[i] - left[i] - 1;
            area = heights[i] * width;
            max = Math.max(max, area);
        }

        return max;


    }
}