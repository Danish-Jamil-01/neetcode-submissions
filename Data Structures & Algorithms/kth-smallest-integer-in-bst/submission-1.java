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
    public int kthSmallest(TreeNode root, int k) {

        ArrayList<Integer> nodes = new ArrayList<>();
        travel(root, nodes);
        // Collections.sort(nodes);
        nodes.sort(null);
        return nodes.get(k-1);
        
    }

    void travel(TreeNode root, ArrayList<Integer> nodes)
    {
        if(root == null)
        return;

        else
        {
            nodes.add(root.val);
            travel(root.left, nodes);
            travel(root.right, nodes);
        }
        return;

    }
}
