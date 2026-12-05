/* structure for link list node
class Node {
    Node next;
    int data;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/
class Solution {
    Node deleteK(Node head, int k) {
        if(head==null || k<=0) return head;
        
        if(k==1) return null;
        Node temp=head;
        Node prev=null;
        int count=0; 
        
        while(temp!=null){
            count++;
            if(count==k){
                prev.next=temp.next;
                count=0;
            }else{
                prev=temp;   
            }
            temp=temp.next;
        }
    return head;
    }
}

/*here we traversal through list by using 2 pointer prev and temp and also whenever our count value become k and we simply 
remove the link by prev.next=temp.next and reset count and do same process */
