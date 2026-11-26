package LinkedList.AdvancedLinkedList.DoublyLinkedList;

public class DoublyLinked {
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

    public static void reversedisplay(Node tail){
        Node temp=tail;
        while(temp!=null){
            System.out.print(temp.data+" <-> ");
            temp=temp.prev;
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
        reversedisplay(c);
    }

}
