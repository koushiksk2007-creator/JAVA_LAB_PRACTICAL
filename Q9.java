public class Q9 {

    static class Node {
        int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    static boolean targetsum(Node head, int target) {
        // find the tail first
        Node tail = head;
        while (tail.next != null)
            tail = tail.next;
        // start the left from head and right from tail
        Node left = head, right = tail;
        while (left != right && left.prev != tail.next) {
            int sum = left.val + right.val;
            if (sum == target)
                return true;
            if (sum < target)
                left = left.next;
            else
                right = right.prev;
        }
        return false;

    }

    public static void main(String[] args) {

    }
}