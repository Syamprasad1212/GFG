/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public Node insert(Node root, int key) {
        // code here
        if(root==null) {
          root=new Node(key);
          return root;
       }
       if(root.data>key){
           root.left=insert(root.left,key);
       }else if(root.data<key){
          root.right= insert(root.right,key);
       }
       
       if(root.data==key){
           return root;
       }
       return root;
    }
}
