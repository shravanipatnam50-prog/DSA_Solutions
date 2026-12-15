/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;
        if(p==root || q==root) return root;
        TreeNode left=lowestCommonAncestor(root.left,p,q);//We recursively searchthe entire left subtree.The result is stored in left.
        TreeNode right=lowestCommonAncestor(root.right,p,q);//We recursively search the entire left subtree.The result is stored in left.
        if(left != null && right != null) 
        {
            return root;
        }
        if(left != null) 
        {
            return left;
        }
        return right;
    }
}