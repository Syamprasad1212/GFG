/* Structure of a Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;

    Node(int val) {
        data = val;
        next = prev = null;
    }
}*/

class Solution {
    public Node delPos(Node head, int k) {
        Node temp=head;
               if(head==null ||head.next==null){
                   return null;
               }
                
                if(k==1){
                    temp=head;
                    head=head.next;
                    head.prev=null;
                    temp.next=null;
                    return head;
                }
                
               for(int i=1;i<k-1&&temp.next!=null;i++){
                   temp=temp.next;
               }
               
               if(temp==null){
                   return head;
               }
               
               if(temp.next.next!=null){
                
                temp.next=temp.next.next;
                temp.next.prev=temp;
               }else{
                   temp.next=null;
               }
                    

               return head;
    }
}
