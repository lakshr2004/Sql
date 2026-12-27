class Solution {

    List<Integer> result = new ArrayList<>();

    public List<Integer> inorderTraversal(TreeNode root) {

        if (root == null) {
            return result;
        }

        // 1. Left
        inorderTraversal(root.left);

        // 2. Root
        result.add(root.val);

        // 3. Right
        inorderTraversal(root.right);

        return result;
    }
}