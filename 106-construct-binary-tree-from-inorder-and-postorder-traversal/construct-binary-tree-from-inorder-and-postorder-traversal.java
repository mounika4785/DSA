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
    int index ;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
         int n = postorder.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < n ; i++) {
          map.put(inorder[i],i);
        }
         index = n-1;
        return findorder(postorder,0,n-1,map);
        
    }
    public TreeNode findorder(int[] postorder, int start , int end , HashMap<Integer,Integer>map){
        
        if(start > end)
            return null;
        int root = postorder[index--];
        TreeNode node = new TreeNode(root);
        int currentindex = map.get(root);
       
        node.right = findorder(postorder,currentindex+1,end,map);
         node.left = findorder(postorder,start,currentindex-1,map);

        return node;
    }
    
}