package LinkedList.AdvancedLinkedList.DoublyLinkedList;

public class DeleteLast {
    public static class Node{
        int data;
        Node next;
        Node prev;
        public Node(int data) {
            this.data=data;
            this.next=null;

        }
    }
    public static Node head;
    public static Node tail;

    public static void deleteLast(Node head){
        if(head==null){
            System.out.println("List is empty");
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.prev.next=null;
    }

    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" <-> ");
            temp=temp.next;
        }
    }

    public static void main(String[] args){
        Node a=new Node(10);
        Node b=new Node(20);
        Node c= new Node(30);
        a.prev=null;
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=null;

        head=a;

        System.out.println("Before deletion:");
        display(head);

        deleteLast(head);

        System.out.println("\nAfter deletion:");
        display(head);
    }
}
