package LinkedList;

public class AddTwoNumRepresentedByLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void main(String[] args) {
        Node l1 = new Node(2);
        l1.next = new Node(4);
        l1.next.next = new Node(3);

        Node l2 = new Node(5);
        l2.next = new Node(6);
        l2.next.next = new Node(4);

        Node dummy = new Node(0);
        Node tail = dummy;
        int carry = 0;

        while (l1!=null || l2!=null || carry!=0) {
            int digit1 = (l1!=null) ? l1.data : 0;
            int digit2 = (l2!=null) ? l2.data : 0;

            int sum = digit1 + digit2 + carry;
            int digit = sum % 10 ;
            carry = sum/10;

            Node newNode = new Node(digit);
            tail.next = newNode;
            tail = tail.next;

            if(l1!=null){
                l1=l1.next;
            }
            if(l2!=null){
                l2=l2.next;
            }
        }
        Node result = dummy.next;
        Node temp = result;
        while (temp!=null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
