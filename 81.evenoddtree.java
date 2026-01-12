class Solution {
    public boolean isEvenOddTree(TreeNode root) {

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        boolean evenLevel = true; // level 0 is even

        while (!q.isEmpty()) {
            int size = q.size();
            int prev = evenLevel ? Integer.MIN_VALUE : Integer.MAX_VALUE;

            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                int val = node.val;

                // Parity check
                if (evenLevel) {
                    if (val % 2 == 0 || val <= prev) return false;
                } else {
                    if (val % 2 != 0 || val >= prev) return false;
                }

                prev = val;

                if (node.left != null) q.add(node.left);
                if (node.right != null) q.add(node.right);
            }

            evenLevel = !evenLevel; // toggle level
        }

        return true;
    }
}
