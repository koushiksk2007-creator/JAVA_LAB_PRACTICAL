class Node {
    int data;
    Node next, prev;

    Node(int newData) {
        data = newData;
        next = prev = null;
    }
}

public class Q3 {

    public static Node insertAfter(Node head, int key, int newData) {
        Node curr = head;

        while (curr != null) {
            if (curr.data == key)
                break;
            curr = curr.next;
        }

        if (curr == null)
            return head;

        Node newNode = new Node(newData);

        newNode.prev = curr;

        newNode.next = curr.next;

        curr.next = newNode;

        if (newNode.next != null)
            newNode.next.prev = newNode;

        return head;
    }

    public static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(" " + curr.data);
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
      
        Node head = new Node(1);
        head.next = new Node(3);
        head.next.prev = head;
        head.next.next = new Node(4);
        head.next.next.prev = head.next;

        System.out.print("Original Linked List:");
        printList(head);

        System.out.print("Inserting Node with data 2 after node 1 :");
        int data = 2;
        int key = 1;
        head = insertAfter(head, key, data);

        printList(head);
    }
}