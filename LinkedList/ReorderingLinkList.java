package LinkedList;

public class ReorderingLinkList {
    static class Node {
        int data;
        Node next;
        Node(int data){
            this.data= data;
            this.next=null;
        }
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }

        Node right = slow.next;
        slow.next = null;

        //rev second list
        Node prev = null;
        Node curr = right;
        Node next;
        while (curr!=null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node first = head;
        Node second = prev;

        while (first!=null && second!=null) {
            Node firstNext = first.next;
            Node secondNext = second.next;

            first.next = second;
            second.next=firstNext;

            first=firstNext;
            second=secondNext;
        }

        //print
        Node temp = head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
