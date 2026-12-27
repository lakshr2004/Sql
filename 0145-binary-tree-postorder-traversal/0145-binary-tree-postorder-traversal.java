class Solution {

    List<Integer> result = new ArrayList<>();

    public List<Integer> postorderTraversal(TreeNode root) {

        if (root == null) {
            return result;
        }
        // 2. Root

        // 1. Left
        postorderTraversal(root.left);

    

        // 3. Right
        postorderTraversal(root.right);
        result.add(root.val);

        return result;
    }
}