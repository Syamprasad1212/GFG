/* Structure of a Binary Search Tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
}; */

class Solution {
    public Node delNode(Node root, int key) {
        if(root==null) return null;


           if(root.data>key){
               root.left=delNode(root.left,key);
           }else if(root.data<key){
               root.right=delNode(root.right,key);
           }else{
               //One or zero childs
               if(root.left==null){
                   return root.right;
               }
               if(root.right==null){
                   return root.left;
               }
               Node curr=root.right;

               while(curr.left!=null){
                   curr=curr.left;
               }
               root.data=curr.data;
               root.right=delNode(root.right,curr.data);

           }
           return root;
    }
}
