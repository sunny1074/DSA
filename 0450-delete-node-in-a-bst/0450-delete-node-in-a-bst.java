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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;
        if(root.val == key){
            if(root.right==null&&root.left==null)return null;
            else if(root.left==null){
                root = root.right;
                return root;
            }else if(root.right==null){
                root = root.left;
                return root;
            }else{
                TreeNode tempLeft = root.left;
                root = root.right;
                root.left = leftNode(root, tempLeft);
                return root;
            }
        }
        root.right = deleteNode(root.right,key);
        root.left = deleteNode(root.left,key);
        return root;
    } 
    public TreeNode leftNode(TreeNode root,TreeNode leftNode){
        TreeNode temp = root;
        while(temp.left!= null) {
            temp = temp.left;
        }
        temp.left = leftNode;
        return root.left;
    }
}