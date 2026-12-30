package bst;

import java.util.ArrayList;
import java.util.List;

public class SuccessorPred {

    List<Integer> succPredBST(TreeNode root, int key) {
        //your code goes here
        List<Integer> result = new ArrayList<>();
        result.add(-1);
        result.add(-1);

        if (root == null) return result;

        // find the key
        TreeNode curr = root;
        while (curr != null && curr.data != key) {
            if (curr.data < key) curr = curr.right;
            else curr = curr.left;
        }

        if (curr == null) return result;

        // predecessor
        if (curr.left != null) {
            TreeNode temp = curr.left;
            while (temp.right != null) {
                temp = temp.right;
            }
            result.set(0, temp.data);
        } else {
            TreeNode temp = root;
            
            while (temp.data != key) {
                if (temp.data < key) {
                    result.set(0, temp.data);
                    temp = temp.right;
                } else {
                    temp = temp.left;
                }
            }
        }

        // successor
        if (curr.right != null) {
            TreeNode temp = curr.right;
            while (temp.left != null) {
                temp = temp.left;
            }
            result.set(1, temp.data);
        } else {
            TreeNode temp = root;
            
            while (temp.data != key) {
                if (temp.data > key) {
                    result.set(1, temp.data);
                    temp = temp.left;
                } else {
                    temp = temp.right;
                }
            }
        }

        return result;
    }
}