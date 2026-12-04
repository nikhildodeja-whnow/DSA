package SelfDSA;
import java.util.Objects;

class Node {
    int value;
    Node next;

    Node(int value) {
        this.value = value;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Add at end
    void add(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Print all nodes
    void print() {
        Node current = head;
        while (current != null) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    void reverseInPlace() {
        if (head==null) {
            return;
        }
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    Node reverseFrom(Node node) {
        Node prev = null;
        Node current = node;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev; // returns new head of reversed half
    }

    boolean checkCycleDetectInList() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    int findMiddle() {
        if (head == null) return -1;
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.value;
    }
    void deleteNthElementFromLast(int lastNthElement) {
        if (head == null) return;
        Node dummy = new Node(0);
        dummy.next = head;
        Node fast = dummy, slow = dummy;

        for (int i = 0; i < lastNthElement; i++) {
            if (fast.next == null) return;
            fast = fast.next;
        }
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        head = dummy.next;
    }

    Node mergeTwoSortedLink(Node secondHead) {
        Node list1 = head;
        Node list2 = secondHead;
        Node dummy = new Node(0);
        Node current = dummy;

        while (list1 != null && list2 != null) {
            if (list1.value <= list2.value) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next; // ✅ move current forward
        }
        if (list1 != null) current.next = list1; // ✅
        if (list2 != null) current.next = list2; // ✅
        return dummy.next;
    }

    Node findInteresection(Node secondHead) {
        Node list1 = head;
        Node list2 = secondHead;

        int length1 = this.getLengthOflist(list1);
        int length2 = this.getLengthOflist(list2);
        int diff = Math.abs(length1 - length2);

        if (length1 > length2) {
            for (int i=0; i < diff; i++) {
                list1 = list1.next;
            }
        } else {
            for (int i=0; i < diff; i++) {
                list2 = list2.next;
            }
        }

        while(list1 != null && list2 != null) {
            if (list1 == list2) {
                return list1;
            }
            list1 = list1.next;
            list2 = list2.next;
        }
        return null;
    }

    int getLengthOflist(Node head) {
        if (head == null) {
            return 0;
        }
        Node current = head;
        int length = 0;
        while(current != null) {
            current = current.next;
            length++;
        }
        return length;
    }

    boolean isPalindrom() {
        // Step 1 → find middle
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // slow = middle node
        // Step 2 → reverse from middle
        Node secondHalf = reverseFrom(slow);

        // Step 3 → compare
        Node p1 = head;
        Node p2 = secondHalf;
        while (p2 != null) {
            if (p1.value != p2.value) return false;
            p1 = p1.next;
            p2 = p2.next;
        }
        return true;
    }
}


public class BasicLinkList {
    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();

        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);
        list1.add(50);
        list1.print();
//        list1.reverseInPlace();
        System.out.println("Rever linklist");
        list1.print();
        // reverese in place
        LinkedList list2 = new LinkedList();
        list2.add(10);
        list2.add(20);
        list2.print();
        System.out.println("Rever linklist");
        list2.reverseInPlace();
        list2.print();

        // cycle detection
        LinkedList list3 = new LinkedList();
        list3.head = new Node(10);
        list3.head.next = new Node(20);
        list3.head.next.next = new Node(30);
        list3.head.next.next.next = new Node(40);
        list3.head.next.next.next.next = new Node(50);
        list3.head.next.next.next.next.next = list3.head.next.next;
        System.out.println(list3.checkCycleDetectInList());
        System.out.println("Print middle from below list");
        LinkedList list4 = new LinkedList();
        list4.add(11);
        list4.add(22);
        list4.add(33);
        list4.add(44);

        // middle element
        list4.print();
        System.out.println("Middle element is : " + list4.findMiddle());
        // Delete element
        System.out.println("Delete 3rd element");
        list1.print();
        list1.deleteNthElementFromLast(3);
        list1.print();

        Node mergeHead = list1.mergeTwoSortedLink(list4.head);

        System.out.println("Merged sorted list:");
        Node current = mergeHead;
        while (current != null) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");

        // intersection
        LinkedList intersectionList1 = new LinkedList();
        LinkedList intersectionList2 = new LinkedList();

        // Create shared nodes
        Node sharedNode = new Node(7);
        sharedNode.next = new Node(9);

        // List1: 1 → 3 → 5 → [7 → 9]
        intersectionList1.add(1);
        intersectionList1.add(3);
        intersectionList1.add(5);
        intersectionList1.head.next.next.next = sharedNode; // point to shared!

        // List2: 2 → 4 → [7 → 9]
        intersectionList2.add(2);
        intersectionList2.add(4);
        intersectionList2.head.next.next = sharedNode; // same shared node!

        Node intersected  = intersectionList1.findInteresection(intersectionList2.head);
        intersectionList1.print();
        intersectionList2.print();
        System.out.println("Intersection value from above list  " +  (intersected != null ? intersected.value : 0));

        LinkedList palindromList = new LinkedList();
        palindromList.add(1);
        palindromList.add(2);
        palindromList.add(3);
        palindromList.add(2);
        palindromList.add(1);
        palindromList.print();
        System.out.println("Is above list palindorm " + palindromList.isPalindrom());
    }
}