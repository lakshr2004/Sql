class Solution {

    List<Integer> result = new ArrayList<>();

    public List<Integer> preorderTraversal(TreeNode root) {

        if (root == null) {
            return result;
        }
        // 2. Root
        result.add(root.val);

        // 1. Left
        preorderTraversal(root.left);

    

        // 3. Right
        preorderTraversal(root.right);

        return result;
    }
}