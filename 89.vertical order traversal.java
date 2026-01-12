class Solution {

    static class NodeInfo {
        TreeNode node;
        int row, col;

        NodeInfo(TreeNode n, int r, int c) {
            node = n;
            row = r;
            col = c;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        // col -> list of (row, value)
        Map<Integer, List<int[]>> map = new TreeMap<>();

        Queue<NodeInfo> q = new LinkedList<>();
        q.add(new NodeInfo(root, 0, 0));

        while (!q.isEmpty()) {
            NodeInfo curr = q.poll();

            map.putIfAbsent(curr.col, new ArrayList<>());
            map.get(curr.col).add(new int[]{curr.row, curr.node.val});

            if (curr.node.left != null)
                q.add(new NodeInfo(curr.node.left, curr.row + 1, curr.col - 1));

            if (curr.node.right != null)
                q.add(new NodeInfo(curr.node.right, curr.row + 1, curr.col + 1));
        }

        List<List<Integer>> result = new ArrayList<>();

        for (List<int[]> list : map.values()) {
            // sort by row first, then value
            Collections.sort(list, (a, b) -> {
                if (a[0] != b[0]) return a[0] - b[0];
                return a[1] - b[1];
            });

            List<Integer> colList = new ArrayList<>();
            for (int[] pair : list) {
                colList.add(pair[1]);
            }
            result.add(colList);
        }

        return result;
    }
}
