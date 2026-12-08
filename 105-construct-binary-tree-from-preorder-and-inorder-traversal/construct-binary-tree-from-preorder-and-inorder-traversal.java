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
    int index = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < n ; i++) {
          map.put(inorder[i],i);
        }
        return findorder(preorder,0,n-1,map);
        
    }
    public TreeNode findorder(int[] preorder, int start , int end , HashMap<Integer,Integer>map){
        if(start > end)
            return null;
        int root = preorder[index++];
        TreeNode node = new TreeNode(root);
        int currentindex = map.get(root);
        node.left = findorder(preorder,start,currentindex-1,map);
        node.right = findorder(preorder,currentindex+1,end,map);

        return node;
    }
}