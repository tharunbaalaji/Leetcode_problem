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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>>result=new ArrayList<>();
        if(root==null)
        {
            return result;
        }
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        boolean leftToRight=true;
        while(!q.isEmpty())
        {
            List<Integer>list=new ArrayList<>();
            int level=q.size();
            for(int i=0;i<level;i++)
            {
                TreeNode curr=q.poll();
                list.add(curr.val);
                if(curr.left!=null)
                {
                    q.offer(curr.left);
                }
                if(curr.right!=null)
                {
                    q.offer(curr.right);
                }
            }
            if(!leftToRight)
            {
                Collections.reverse(list);
            }
            result.add(list);
            leftToRight=!leftToRight;
            
        }
        return result;
        
    }
}
