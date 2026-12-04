package SelfDSA;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Arrays;

public class SlidingWindowMaximum {

  public static int[] maxSlidingWindow(int[] arr, int k) {
    int n = arr.length;
    int[] result = new int[n - k + 1];
    int resultIdx = 0;
    Deque<Integer> deque = new ArrayDeque<>(); // stores indexes

    for (int i = 0; i < n; i++) {

      // Step 1 → remove from FRONT if out of window
      if (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
        deque.pollFirst();
      }

      // Step 2 → remove from BACK if smaller than current
      while (!deque.isEmpty() && arr[deque.peekLast()] < arr[i]) {
        deque.pollLast();
      }

      // Step 3 → add current index to back
      deque.addLast(i);

      // Step 4 → front is always max, add to result
      if (i >= k - 1) {
        result[resultIdx++] = arr[deque.peekFirst()];
      }
    }

    return result;
  }

  public static void main(String[] args) {
    int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
    System.out.println("Input:  " + Arrays.toString(arr));
    System.out.println("Output: " + Arrays.toString(maxSlidingWindow(arr, 3)));
    // [3, 3, 5, 5, 6, 7]

    int[] arr2 = {1, 2, 3, 4, 5, 6};
    System.out.println("Input:  " + Arrays.toString(arr2));
    System.out.println("Output: " + Arrays.toString(maxSlidingWindow(arr2, 2)));
    // [2, 3, 4, 5, 6]
  }
}