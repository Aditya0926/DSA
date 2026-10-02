package LinkedList;

public class SortListUsingMergeSort {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node SortedList(Node head){
        //Base case
        if(head == null || head.next == null){
            return head;
        }
        //Middle
        Node slow = head;
        Node fast = head.next;
        while (fast!=null && fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }

        //Split
        Node right = slow.next;
        slow.next = null;

        Node leftSorted = SortedList(head);
        Node rightSorted = SortedList(right);

        Node dummy = new Node(0);
        Node tail = dummy;

        while (leftSorted!=null && rightSorted!=null) {
            if(leftSorted.data<=rightSorted.data){
                tail.next=leftSorted;
                leftSorted = leftSorted.next;
            }else{
                tail.next= rightSorted;
                rightSorted= rightSorted.next;
            }
            tail= tail.next;
        }

        //adding remaining list --> attach remaining list..
        if(leftSorted!=null){
            tail.next=leftSorted;
        }else{
            tail.next=rightSorted;
        }

        return dummy.next;
    }
    public static void main(String[] args) {
        Node head = new Node(4);
        head.next = new Node(2);
        head.next.next = new Node(1);
        head.next.next.next = new Node(3);

        Node temp = SortedList(head);
        while (temp!=null) {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
