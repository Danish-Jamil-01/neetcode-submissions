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
    public List<List<Integer>> levelOrder(TreeNode root) {

        if(root == null)
        return new ArrayList<List<Integer>>();

        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> res = new ArrayList<>();
        q.offer(root);

        while(q.size() != 0)
        {
            // Queue<Integer> t = new LinkedList<>(q);
            List<TreeNode> temp = new ArrayList<>();
            while(q.size() != 0)
            {
                temp.add(q.poll());
            }
            List<Integer> x = new ArrayList<>();

            for(TreeNode ch : temp)
            {
                x.add(ch.val);
                if(ch.left != null)
                q.offer(ch.left);
                if(ch.right != null)
                q.offer(ch.right);
            }
            res.add(x);
        }
        return res;
    }
}
