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
    Map<Integer, Integer> map = new HashMap<>();
    int preIndex  = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map.clear();
        preIndex = 0;

        preIndex = 0;
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }

        return build(preorder, 0, inorder.length - 1);

    }

    private  TreeNode build(int[] preorder, int min, int max){
        if(min > max) return null;
        // the node we are looking at 
        TreeNode root = new TreeNode(preorder[preIndex++]);

        //we start at preorder[0] so boom we van get root in inorder
        int mid = map.get(root.val);

        root.left = build(preorder, min, mid-1);
        root.right = build(preorder, mid+1, max);
        
        return root;
    }
}
