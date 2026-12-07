// ==========================================================
// 707. Design Linked List
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 9 ms (Beats 75%)
// Memory     : 46.4 MB (Beats 64%)
// Link       : https://leetcode.com/problems/design-linked-list/
// ==========================================================

class MyLinkedList {

    class Node
    {
        int val;
        Node next;

        Node(int val){
            this.val=val;
        }
    }

    Node head;
    Node tail;
    int size;

    public MyLinkedList() {
        head=null;
        tail=null;
        size=0;


        
    }
    
    public int get(int index) {
        if(index<0 || index>=size)
        {
            System.out.println("error");
            return -1;
        }

        Node x=head;

        for(int i=0;i<index;i++)
        {
            x=x.next;
        }

        return x.val;
        
        }

        
        
    
    
    public void addAtHead(int val) {
        Node temp=new Node(val);
        if(head==null && tail==null)
        {
            head=temp;
            tail=temp;
        }
        else
        {
            temp.next=head;
            head=temp;
        }
        size++;  
    }
    
    public void addAtTail(int val) {
        Node temp=new Node(val);
        if(head==null && tail==null)
        {
            head=temp;
            tail=temp;
        }
        else
        {
            tail.next=temp;
            tail=temp;
        }
        size++;
        
    }
    
    public void addAtIndex(int index, int val) {
        Node temp=new Node(val);

        if(index<0)
        {
            index=0;
        }

        if(index>size)
        {
            return;
        }
        if(index==0)
        {
            addAtHead(val);
            return;
        }
        else if(index==size)
        {
            addAtTail(val);
            return;
        }
        else
        {
            Node x=head;
            for(int i=0;i<index-1;i++)
            {
                x=x.next;
            }
            temp.next=x.next;
            x.next=temp;
            size++;
        }
        
    }
    
    public void deleteAtIndex(int index) {

        if(index<0 || index>=size)
        {
            return;
        }
        if(index==0)
        {
            head=head.next;

            if(head==null)
            {
                tail=null;
            }
        }
        else
        {
            Node x=head;
            for(int i=0;i<index-1;i++)
            {
                x=x.next;
            }
            x.next=x.next.next;

            if(index==size-1)
            {
                tail=x;
            }
        }
        size--;
        
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */