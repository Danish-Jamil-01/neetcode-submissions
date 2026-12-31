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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if(subRoot == null)
        return true;

        if(root == null)
        return false;


        if(eql(root, subRoot))
        return true;

        else
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    boolean eql(TreeNode a, TreeNode b)
    {
        if(a == null && b == null)
        return true;

        if(a == null || b == null || a.val != b.val)
        return false;

        return eql(a.left, b.left) && eql(a.right, b.right);
        
    }
}
