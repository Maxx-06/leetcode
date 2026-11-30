
class Solution {
    public int maximalRectangle(char[][] matrix) {

        int row = matrix.length;
        int col = matrix[0].length;

        int[] heights = new int[col];

        int maxArea = 0;

        // Process each row
        for (int i = 0; i < row; i++) {

            // Step 1: Update histogram heights
            for (int j = 0; j < col; j++) {

                if (matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            // Step 2: Find smaller element on left
            int[] left = new int[col];
            int[] right = new int[col];

            Stack<Integer> s = new Stack<>();

            for (int j = 0; j < col; j++) {

                while (!s.isEmpty() &&
                       heights[s.peek()] >= heights[j]) {
                    s.pop();
                }

                left[j] = s.isEmpty() ? -1 : s.peek();

                s.push(j);
            }

            // Step 3: Find smaller element on right
            s.clear();

            for (int j = col - 1; j >= 0; j--) {

                while (!s.isEmpty() &&
                       heights[s.peek()] >= heights[j]) {
                    s.pop();
                }

                right[j] = s.isEmpty() ? col : s.peek();

                s.push(j);
            }

            // Step 4: Calculate maximum area
            for (int j = 0; j < col; j++) {

                int width = right[j] - left[j] - 1;
                int area = heights[j] * width;

                maxArea = Math.max(maxArea, area);
            }
        }

        return maxArea;
    }
}
