package LinkedList;

public class RotatingLinkedListByKposition {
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

        Node temp = head;
        int length = 0;
        while (temp !=null) {
            length++;
            temp = temp.next;
        }
        System.out.println(length);

        int k = 7;  //Rotate by K position
        k=k%length;
        System.out.println(k);

        Node tail = head;
        while (tail.next!=null) {
            tail=tail.next;
        }
        tail.next = head;

        for(int i=0;i<length-k;i++){
            tail=tail.next;
        }

        head = tail.next;
        tail.next = null;

        System.out.println("FINAL RESULT");
        Node res = head;
        while (res!=null) {
            System.out.println(res.data);
            res=res.next;
        }
    }
}
