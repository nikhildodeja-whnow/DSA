package SelfDSA;

class Queue {
  int[] arr;
  int front;
  int rear;
  int size;
  int capacity;

  Queue(int capacity) {
    this.arr = new int[capacity];
    this.front = 0;
    this.rear = 0;
    this.size = 0;
    this.capacity = capacity;
  }

  boolean isEmpty() {
    return this.size == 0;
  }

  boolean isFull() {
    return this.capacity == this.size;
  }

  void enqueue(int val) {
    if (this.isFull()) {
      System.out.println("Queue is full");
      return;
    }
    this.arr[this.rear] = val;
    this.rear = (this.rear + 1) % this.capacity;
    this.size++;
  }

  int dequeue() {
    if (this.isEmpty()) {
      System.out.println("Queue is empty");
      return -1;
    }
    int val = this.arr[this.front];
    this.front = (this.front + 1) % this.capacity;
    this.size--;
    return val;
  }

  int peek() {
    if (this.isEmpty()) {
      System.out.println("Queue is empty");
      return -1;
    }
    return this.arr[this.front];
  }
}

public class QueueBasic {
  public static void main(String[] args) {
    Queue q = new Queue(5);

    q.enqueue(10);
    q.enqueue(20);
    q.enqueue(30);
    q.enqueue(40);
    q.enqueue(50);

    System.out.println("Peek: " + q.peek());           // 10
    System.out.println("Dequeue: " + q.dequeue());     // 10
    System.out.println("Dequeue: " + q.dequeue());     // 20
    System.out.println("Peek: " + q.peek());           // 30

    q.enqueue(60);
    System.out.println("Enqueue 60");
    System.out.println("Dequeue: " + q.dequeue());     // 30
    System.out.println("Dequeue: " + q.dequeue());     // 40
    System.out.println("Dequeue: " + q.dequeue());     // 50
    System.out.println("Dequeue: " + q.dequeue());     // 60
    System.out.println("Dequeue: " + q.dequeue());     // Queue is empty → -1
  }
}