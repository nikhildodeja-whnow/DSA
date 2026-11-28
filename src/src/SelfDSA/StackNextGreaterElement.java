package SelfDSA;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.HashMap;

public class StackNextGreaterElement {

  public static int[] nextGreaterElements(int[] nums1, int nums2[]) {
    int[] result = new int[nums1.length];
    Map<Integer, Integer> map = new HashMap<>();
    Deque<Integer> stack = new ArrayDeque<>();

    for(int num: nums2) {
      while (!stack.isEmpty() && num > stack.peek()) {
        map.put(stack.pop(), num);
      }
      stack.push(num);
    }

    while (!stack.isEmpty()) {
      Integer num = stack.pop();
      map.put(num, -1);
    }

    for(int i = 0; i < nums1.length; i++) {
      result[i] = map.getOrDefault(nums1[i], -1);
    }

    return result;
  }
  public static void main(String[] args) {
    int[] nums1 = new int[]{4,1,2};
    int[] nums2 = new int[]{1,3,4,2};
    int[] result = nextGreaterElements(nums1, nums2);
    System.out.println(java.util.Arrays.toString(result));
  }
}
