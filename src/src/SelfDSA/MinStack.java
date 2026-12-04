import java.util.Stack;

class MinStack {
    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);
        // Push to minStack if it's empty or val is <= current min
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {
        int removed = stack.pop();
        // If the popped value is the current minimum, remove it from minStack too
        if (removed == minStack.peek()) {
            minStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();

        minStack.push(5);
        minStack.push(3);
        minStack.push(7);
        minStack.push(2);

        System.out.println("Top: " + minStack.top());       // 2
        System.out.println("Min: " + minStack.getMin());    // 2

        minStack.pop();
        System.out.println("After pop:");
        System.out.println("Top: " + minStack.top());       // 7
        System.out.println("Min: " + minStack.getMin());    // 3

        minStack.pop();
        System.out.println("After pop:");
        System.out.println("Top: " + minStack.top());       // 3
        System.out.println("Min: " + minStack.getMin());    // 3

        minStack.pop();
        System.out.println("After pop:");
        System.out.println("Top: " + minStack.top());       // 5
        System.out.println("Min: " + minStack.getMin());    // 5
    }
}

