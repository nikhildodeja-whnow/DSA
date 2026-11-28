package SelfDSA;
import java.util.Deque;
import java.util.ArrayDeque;

public class StackMaxAreaOfBar {

  public static int maxStackHeight(int[] heights) {
    int maxArea = 0;
    Deque<Integer> stack = new ArrayDeque<>();

    for (int i = 0; i < heights.length; i++) {
      int currentHeight = heights[i];
      while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
        int idx = stack.pop();
        int height = heights[idx];
        int width = stack.isEmpty() ? i : i - stack.peek() - 1;
        int area = height * width;
        maxArea = Math.max(area, maxArea);
      }
      stack.push(i);
    }

    while (!stack.isEmpty()) {
      int idx = stack.pop();
      int height = heights[idx];
      int width = stack.isEmpty() ? heights.length : heights.length - stack.peek() - 1;
      maxArea = Math.max(height * width, maxArea);
    }

    return maxArea;
  }

  public static void main(String[] args) {
    int[] heights = {2, 1, 5, 7, 6, 6,6,6,6, 2, 3};
    System.out.println("Max area: " + maxStackHeight(heights)); // 10 ✅

    int[] heights2 = {2, 4};
    System.out.println("Max area: " + maxStackHeight(heights2)); // 4 ✅

    int[] heights3 = {1};
    System.out.println("Max area: " + maxStackHeight(heights3)); // 1 ✅
  }
}