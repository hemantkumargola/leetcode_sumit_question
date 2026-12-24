class Solution {

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        findMax(root);
        return maxSum;
    }

    public int findMax(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = Math.max(0, findMax(root.left));
        int right = Math.max(0, findMax(root.right));
        int currentPath = root.val + left + right;
        maxSum = Math.max(maxSum, currentPath);
        return root.val + Math.max(left, right);
    }
}

// Time Complexity: O(N)
// Space Complexity: O(H)