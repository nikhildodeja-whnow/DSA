package SelfDSA;
import java.util.Stack;

// basic class non used
class Stacks {
    int[] arr;
    int top;
    int capacity;

    Stacks(int capacity) {
        this.arr = new int[capacity];
        this.top = -1;
        this.capacity = capacity;
    }

    boolean isFull() {
        return this.top == this.capacity - 1;
    }

    boolean isEmpty() {
        return this.top == -1;
    }

    void push(int value) {
        if (isFull()) {
            System.out.println("Stack is full!");
            return;
        }
        this.arr[++top] = value;
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        return this.arr[this.top--];
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        return this.arr[this.top];
    }
}

public class stackOperations {

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char ch = stack.pop();
                if ((c == ')' && ch != '(') ||
                        (c == ']' && ch != '[') ||
                        (c == '}' && ch != '{')) return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String brackets = "[{()}]";
        boolean isValidParentheses = isValid(brackets);
        System.out.println("Is valid: " + isValidParentheses);
    }
}
