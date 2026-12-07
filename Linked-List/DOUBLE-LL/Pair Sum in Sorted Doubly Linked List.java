/* Structure of Doubly Linked List Node
class Node {
    public int data;
    public Node next;
    public Node prev;

    public Node(int val) {
        data = val;
        next = null;
        prev = null;
    }
}; */

class Solution {
    public ArrayList<ArrayList<Integer>> givenSumPairs(Node head, int target) {
        // code here
        Node r=head;
        Node l=head;
        
        ArrayList<ArrayList<Integer>>res=new ArrayList<>();
        
        while(r.next!=null){
            r=r.next;
        }
        
        while(l!=r && l.prev!=r){
            int sum=r.data+l.data;
            if(sum==target){
                ArrayList<Integer>map=new ArrayList<>();
                map.add(l.data);
                map.add(r.data);
                res.add(map);
                r=r.prev;
                l=l.next;
            }else if(sum<target){
                l=l.next;
            }else{
                r=r.prev;
            }
        }
        return res;
    }
}
