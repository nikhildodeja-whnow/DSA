package SelfDSA;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Stack;

public class TempratureProblemInStack {
    public static int[] dayOfTemprature(int[] temprature) {
        int[] output = new int[temprature.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < temprature.length; i++) {
            while (!stack.isEmpty() && temprature[i] > temprature[stack.peek()]) {
                int index = stack.pop();
                output[index] = i - index;
            }
            stack.push(i);
        }
        return output;
    }

    public static void main(String[] args) {
        int[] temp = {73, 74, 78, 71};
        System.out.println(java.util.Arrays.toString(dayOfTemprature(temp)));
        // Output: [1, 1, 0, 0]
    }
}
