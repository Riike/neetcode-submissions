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
    public int goodNodes(TreeNode root) {
        return numOfGood(root, root.val);
    }

    public int numOfGood(TreeNode root, int curMax){
        if(root == null) return 0;

        int good = 0;
        if(root.val >= curMax){
            //then good
            good = 1 ;
        }

        int newMax = Math.max(curMax, root.val);
        return good + numOfGood(root.left, newMax) + numOfGood(root.right, newMax);
        
    }
}
