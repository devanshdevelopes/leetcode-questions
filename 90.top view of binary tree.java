import java.util.*;

class Solution {

    static class Pair {
        TreeNode node;
        int hd;

        Pair(TreeNode n, int h) {
            node = n;
            hd = h;
        }
    }

    public static List<Integer> topView(TreeNode root) {

        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        TreeMap<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(root, 0));

        while (!q.isEmpty()) {
            Pair curr = q.poll();

            // first node at this horizontal distance
            map.putIfAbsent(curr.hd, curr.node.val);

            if (curr.node.left != null)
                q.add(new Pair(curr.node.left, curr.hd - 1));

            if (curr.node.right != null)
                q.add(new Pair(curr.node.right, curr.hd + 1));
        }

        for (int val : map.values()) {
            result.add(val);
        }

        return result;
    }
}
