class Solution {
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int ans =  root.val;
        while (!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i<size;i++){
                TreeNode node = q.poll();
                if(i==0){
                    ans = node.val;

                }
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
        }
        return ans;




        
    }
}