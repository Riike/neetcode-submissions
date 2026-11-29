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
    int count;
    int keth;
    public int kthSmallest(TreeNode root, int k) {
        this.count = k;
        keth = 0;
        inorder(root);
        return keth;
    }

    private void inorder(TreeNode root) {
        if (root == null || count == 0) {
            return;
        }

        inorder(root.left);
        count--;
        if (count == 0) {
            keth = root.val;
            return;
        }

        inorder(root.right);
    }
}
