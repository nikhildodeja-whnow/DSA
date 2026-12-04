package SelfDSA;
import java.util.ArrayDeque;
import java.util.Deque;

class QueueS {
  Deque<Integer> stack1 = new ArrayDeque<>();
  Deque<Integer> stack2 = new ArrayDeque<>();

  void enqueue(int val) {
    stack1.push(val);
  }

  int dequeue() {
    pour();
    return stack2.isEmpty() ? -1 : stack2.pop();
  }

  int peek() {
    pour();
    return stack2.isEmpty() ? -1 : stack2.peek();
  }

  void pour() {
    if (stack2.isEmpty()) {
      while (!stack1.isEmpty()) {
        stack2.push(stack1.pop());
      }
    }
  }
}

public class QueueUsingStacks {
  public static void main(String[] args) {
    QueueS q = new QueueS();
    q.enqueue(1);
    q.enqueue(2);
    q.enqueue(3);
    System.out.println("Dequeue: " + q.dequeue()); // 1
    System.out.println("Dequeue: " + q.dequeue()); // 2
    System.out.println("Peek: "    + q.peek());    // 3
  }
}
