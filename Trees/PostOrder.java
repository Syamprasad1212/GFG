/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public void helper(TreeNode root,List<Integer>res){
         if(root==null) return;
        helper(root.left,res);
        helper(root.right,res);
        res.add(root.val);
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer>res=new ArrayList<>();
        helper(root,res);
        return res;

    }
}

/*Recursive Preorder Traversal
1. Use a helper function that takes the current tree node and the result ArrayList.
2. Since recursion handles the traversal automatically, no explicit Stack is required.
3. Check if the current node is null. If so, return.
4. Add the current node's value to the result ArrayList.
5. Recursively call the helper function for the left child.
6. Recursively call the helper function for the right child.
7. The result ArrayList is passed by reference, so there is no need to return it from the helper function.
Traversal order: Root → Left → Right

Time Complexity: O(N) — Every node is visited once.

Space Complexity: O(H) — Recursion call stack, where H is the height of the tree.*/
