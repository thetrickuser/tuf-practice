package bst;

import java.util.ArrayList;
import java.util.List;

public class BSTIterator {
    private List<Integer> inorder = new ArrayList<>();
    private int idx = 0;

    public BSTIterator(TreeNode root) {
        populateInorder(root);
    }

    public boolean hasNext() {
        return idx < inorder.size();
    }

    public int next() {
        if (hasNext()) return inorder.get(idx++);
        return Integer.MIN_VALUE;
    }

    private void populateInorder(TreeNode root) {
        if (root == null) {
            return;
        }

        populateInorder(root.left);
        inorder.add(root.data);
        populateInorder(root.right);
    }

    public void printInorder() {
        inorder.stream().forEach(node -> IO.println(node));
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(7);
        root.left = new TreeNode(3);
        root.right = new TreeNode(15);
        root.right.left = new TreeNode(9);
        root.right.right = new TreeNode(20);

        BSTIterator iterator = new BSTIterator(root);
        IO.println(iterator.next());
        IO.println(iterator.next());
        IO.println(iterator.hasNext());
        IO.println(iterator.next());
        IO.println(iterator.hasNext());
        IO.println(iterator.next());
        IO.println(iterator.hasNext());
        IO.println(iterator.next());
        IO.println(iterator.hasNext());
    }
}