package LinkedList;

public class RevLinkListInKgroups {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);

        int k = 3;
        Node groupPrev = null;
        Node prev = null;
        Node curr = head;
        Node next;

        while (curr != null) {
            Node check = curr;
            boolean enoughNodes = true;
            for (int i = 0; i < k; i++) {
                if (check == null) {
                    enoughNodes = false;
                    break;
                }
                check = check.next;
            }
            if(!enoughNodes){
                break;
            }
            Node groupTail = curr;
            prev = null;
            for (int i = 0; i < k; i++) {
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            if (groupPrev == null) {
                head = prev;
            } else {
                groupPrev.next = prev;
            }
            groupTail.next = curr;
            groupPrev = groupTail;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
