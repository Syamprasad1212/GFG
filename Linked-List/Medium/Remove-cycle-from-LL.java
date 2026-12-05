/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int val) {
        data = val;
        next = null;
    }
} */
class Solution {
    public static void removeLoop(Node head) {
        // code here
               Node s=head;
               Node f=head;
               Node prev=null;

               while(f!=null && f.next!=null){
                   s=s.next;
                   f=f.next.next;
                   if(s==f){
                      break;
                  }
               }
               if(s!=f) return;
               
               s=head;
               
               if(s==f){//This means loop strating at head
                    while(f.next!=s){
                        f=f.next;
                    }
               }else{
                   while(s.next!=f.next){
                       s=s.next;
                       f=f.next;
                   }
               }
               f.next=null;
              
              
    }
}

/*First use first and slow pointers to find loop exist or not and then once we conform loop exist move slow pointer to head and before 
checking , check whether both pointer pointing to head thats a edge case if not okay if pointing to head then move f pointer untill 
s.next==f.next and make f.next=null or move slow pointer untill it next is f and make it null*/
