class StockSpanner {
    private Stack<int[]> stack; // (80, 0) number , index of it 80 
    private int index;
    public StockSpanner() {
        stack = new Stack<>();
        index = 0;
    }
    
    public int next(int price) {
        int ans;
        while( !stack.isEmpty() && stack.peek()[0] <= price) {
            stack.pop();
        }
        if( stack.isEmpty() ) {
            ans = index + 1;
        } else {
            ans = index - stack.peek()[1];
        }
        // either stack is empty 
        //either stack hold grater number 
        //either it less so pop
        stack.push(new int[] {price, index++});
        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */