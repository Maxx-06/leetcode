class Solution {
    public int trap(int[] arr) {
        int[] leftMax = new int[arr.length];
        int[] rightMax = new int[arr.length];

        // Maximum from left
        leftMax[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], arr[i]);
        }

        // Maximum from right
        rightMax[arr.length - 1] = arr[arr.length - 1];

        for (int i = arr.length - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], arr[i]);
        }

        int maxArea = 0;
        for(int i=0; i<arr.length; i++) {
            int min = Math.min(rightMax[i], leftMax[i]);
            maxArea += min - arr[i];
        }

        return maxArea;
    }
}