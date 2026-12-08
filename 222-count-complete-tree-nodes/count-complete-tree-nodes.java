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
    public int countNodes(TreeNode root) {
         if(root==null)
         {
            return 0;
         }
         TreeNode left=root;
         TreeNode right=root;
         int lh=0;
         int rh=0;
         while(left!=null)
         {
            lh++;
            left=left.left;
         }
         while(right!=null)
         {
            rh++;
            right=right.right;
         }
         if(lh==rh)
         {
            return (1<<lh)-1;
         }
         return 1+countNodes(root.left)+countNodes(root.right);
        
    }
}