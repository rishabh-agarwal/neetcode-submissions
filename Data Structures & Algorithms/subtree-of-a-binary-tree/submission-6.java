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
        String rootTree = preOrderTraversal(root);
        String subRootTree = preOrderTraversal(subRoot);

        return rootTree.contains(subRootTree);
    }

    public String preOrderTraversal(TreeNode t){
        StringBuilder sb = new StringBuilder();

        if(t == null){
            return "null";
        }

        sb.append(t.val);
        sb.append(preOrderTraversal(t.left));
        sb.append(preOrderTraversal(t.right));

        return sb.toString();
    }
}
