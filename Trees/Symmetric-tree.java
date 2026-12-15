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
    public boolean same(TreeNode p,TreeNode q){
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val!=q.val) return false;
        return same(p.left,q.right)&&same(p.right,q.left);
    }
    public boolean isSymmetric(TreeNode root) {
        if(root==null) return true;
        return same(root.left,root.right);
    }
}


/*SUBMITTED

Approach (Recursive – DFS)
Initially, I pass the left and right children of the root to a helper function. 
In the helper function, I check whether both nodes are null. If both are null, they are symmetric, 
so I return true. If either one is null or their values don't match, I return false. 
Otherwise, I recursively compare the opposite children: left of the first node with right of 
the second node, and right of the first node with left of the second node. If both comparisons are true, 
the tree is symmetric.
Complexity Analysis
- Time Complexity: O(N) – Each node is visited at most once.
- Space Complexity: O(H) – Recursive call stack depends on the height of the tree. Worst case: O(N), 
balanced tree: O(log N).*/
