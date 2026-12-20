package binarytree;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/

public class SerializeBT {
    
    public String serialize(TreeNode root) {
        if (root == null) return "";
        
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node != null) {
                sb.append(node.data);
                q.offer(node.left);
                q.offer(node.right);
            } else {
                sb.append("null");
            }
            sb.append(",");
        }

        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        if (data == null || data.length() == 0) return null;
        
        String[] vals = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        int i = 1;
        while (!q.isEmpty() && i < vals.length) {
            TreeNode parent = q.poll();

            if (!vals[i].equals("null")) {
                parent.left = new TreeNode(Integer.parseInt(vals[i]));
                q.offer(parent.left);
            }
            i++;

            if (i < vals.length && !vals[i].equals("null")) {
                parent.right = new TreeNode(Integer.parseInt(vals[i]));
                q.offer(parent.right);
            }
            i++;
        }

        return root;    
    }
}

/*
 * Your Codec object will be instantiated and called as such:
 * Codec ser = new Codec();
 * Codec deser = new Codec();
 * String tree = ser.serialize(root);
 * TreeNode ans = deser.deserialize(tree);
 * return ans;
 */