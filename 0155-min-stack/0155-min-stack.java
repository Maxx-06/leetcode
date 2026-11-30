
class MinStack {
    Stack<Integer> stack;
    Stack<Integer> supportStack;

    public MinStack() {
        stack = new Stack<>();
        supportStack = new Stack<>();
    }

    public void push(int value) {
        stack.push(value);

        if (supportStack.isEmpty() || value <= supportStack.peek()) {
            supportStack.push(value);
        }
    }

    public void pop() {
        if (stack.isEmpty()) {
            return;
        }

        int val = stack.pop();

        if (val == supportStack.peek()) {
            supportStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return supportStack.peek();
    }
}
