class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        int[] result = new int[n]; // defaults to 0 in Java
        Stack<Integer> s = new Stack<>(); 

        for (int i = n-1; i >= 0; i--) {
            
            while(!s.isEmpty() && temp[i] >= temp[s.peek()]){
                s.pop();
            }

            if(s.isEmpty()) {
                result[i] = 0;
            } else {
                result[i] = s.peek() - i;
            }

            s.push(i);
        }

        return result;
    }
}