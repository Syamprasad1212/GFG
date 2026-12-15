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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode>q=new LinkedList<>();
        List<Integer>res=new ArrayList<>();
        if(root==null) return res;
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
            TreeNode curr=null;
            while(size-->0){
                curr=q.poll();
                if(curr.left!=null){
                    q.offer(curr.left);
                }

                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
            res.add(curr.val);
        }
        return res;
    }
}


/*SUBMITTED

Approach (Level Order Traversal – BFS)
This problem is similar to the standard level order traversal. Initially, I push the root node into the queue. Then, for each level, I calculate the current queue size and traverse exactly those nodes. Since we need the rightmost element of every level, I simply store the last element processed at that level in the result list. After processing all levels, I return the resultant list.
Complexity Analysis
- Time Complexity: O(N) – Every node is visited exactly once.
- Space Complexity: O(N)– The queue can store up to O(N) nodes in the worst case.*/
