package LinkedList;

import java.util.PriorityQueue;

public class MergeKSortedLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node head1 = new Node(1);
        head1.next = new Node(4);
        head1.next.next = new Node(7);

        Node head2 = new Node(2);
        head2.next = new Node(5);
        head2.next.next = new Node(8);

        Node head3 = new Node(3);
        head3.next = new Node(6);
        head3.next.next = new Node(9);

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.data - b.data);

        pq.add(head1);
        pq.add(head2);
        pq.add(head3);

        Node dummy = new Node(0);
        Node tail = dummy;

        while (!pq.isEmpty()) {
            Node smallest = pq.poll();

            tail.next = smallest;
            tail = tail.next;

            if (smallest.next != null) {
                pq.add(smallest.next);
            }
        }
        Node temp = dummy.next;
        while (temp!=null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
