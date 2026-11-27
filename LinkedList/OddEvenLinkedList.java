package LinkedList;

public class OddEvenLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        Node odd = head;
        Node even = head.next;
        Node evenHead = even;

        while (even!=null && even.next !=null) {
            odd.next=even.next;
            odd = odd.next;

            even.next=odd.next;
            even = even.next;
        }
        odd.next = evenHead;

        Node temp = head;
        while (temp!=null) {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }

}
