/* Structure of a doubly link list node
class Node {
    int data;
    Node prev, next;
    Node(int x) {
        data = x;
        prev = null;
        next = null;
    }
}*/

class Solution {
    public Node rotateDLL(Node head, int k) {
        // code here
        if(head==null ||head.next==null ||k==0){
                    return head;
                }
                
                Node temp=head;
                int len=1;
                while(temp.next!=null){
                    temp=temp.next;
                    len++;
                }
                k=k%len;

                if(k==0) return head;

                temp.next=head;
                head.prev=temp;
                temp=head;

                for(int i=1;i<k;i++){
                    temp=temp.next;
                }
                head=temp.next;
                temp.next=null;
                head.prev=null;
                return head;
    }
}
