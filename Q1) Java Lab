
public class creatdoublyLLandprintit {

    static class Node {
        int val;
        Node next;
        Node prev;
    }

    // print Backward
    static void printBackward(Node tail) {
        Node current = tail;

        while (current != null) {
            System.out.print(current.val + " ");
            current = current.prev;
        }

        System.out.println();
    }

    // Forward print
    static void printForward(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        Node head = null;
        Node tail = null;

        // Creating doubly linked list
        for (int i = 1; i <= 5; i++) {
            Node newNode = new Node();
            newNode.val = i * 10;
            newNode.next = null;
            newNode.prev = tail;

            if (head == null) {
                head = newNode;
            } else {
                tail.next = newNode;
            }

            tail = newNode;
        }

        // Calling functions
        printForward(head);
        printBackward(tail);
    }
}
