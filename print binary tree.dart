import java.util.*;

class Solution {

    public List<List<String>> printTree(TreeNode root) {

        int height = getHeight(root);
        int rows = height;
        int cols = (1 << height) - 1;

        List<List<String>> res = new ArrayList<>();

        // Initialize matrix with ""
        for (int i = 0; i < rows; i++) {
            List<String> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                row.add("");
            }
            res.add(row);
        }

        // Place nodes
        fill(res, root, 0, (cols - 1) / 2, height);

        return res;
    }

    // Fill matrix recursively
    private void fill(List<List<String>> res, TreeNode root, int r, int c, int height) {
        if (root == null) return;

        res.get(r).set(c, String.valueOf(root.val));

        int offset = 1 << (height - r - 2);

        if (root.left != null) {
            fill(res, root.left, r + 1, c - offset, height);
        }

        if (root.right != null) {
            fill(res, root.right, r + 1, c + offset, height);
        }
    }

    // Compute height of tree
    private int getHeight(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(getHeight(root.left), getHeight(root.right));
    }
}
