class Solution {
    public boolean get(TreeNode node, HashSet<Integer> set, int k) {
        if (node == null)
            return false;

        if (set.contains(k - node.val))
            return true;

        set.add(node.val);

        return get(node.left, set, k) || get(node.right, set, k);
    }

    public boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> set = new HashSet<>();
        return get(root, set, k);
    }
}