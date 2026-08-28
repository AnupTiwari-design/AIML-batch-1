package day_7;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        next=null;
    }
}

public class sll {
    Node head;
    sll(){
        head=null;
    }
    void insert_at_end(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        Node temp=head;
        while (temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;

    }
    void dispaly(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        Node temp=head;
        while (temp!=null)
        {
            System.out.print(temp.data+ "->");
            temp=temp.next;
        }
        System.out.print("null");
    }

    public static void main(String[] args) {
        sll ob=new sll();
        ob.insert_at_end(10);
        ob.insert_at_end(20);
        ob.insert_at_end(30);
        ob.dispaly();
    }
}
