package SelfDSA;
import java.util.HashMap;
import java.util.Deque;
import java.util.Map;
import java.util.ArrayDeque;

public class NextGreaterElement {
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            result[i] = -1; // default
            boolean found = false;

            for (int j = 0; j < nums2.length; j++) {
                if (nums2[j] == nums1[i]) {
                    found = true; // found in nums2!
                }
                if (found && nums2[j] > nums1[i]) {
                    result[i] = nums2[j]; // first greater!
                    break;
                }
            }
        }
        return result;
    }
    public static int[] nextGreaterElementOptimized(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int num : nums2) {
            while (!stack.isEmpty() && num > stack.peek()) {
                map.put(stack.pop(), num);
            }
            stack.push(num);
        }

        while (!stack.isEmpty()) {
            map.put(stack.pop(), -1);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.getOrDefault(nums1[i], -1);
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums1 = new int[] {5,4,3,2,1,8};
        int[] nums2 = new int[] {6,1,8,5,21,3,2,3,4};
        System.out.println(java.util.Arrays.toString(nextGreaterElementOptimized(nums1, nums2)));

    }
}
