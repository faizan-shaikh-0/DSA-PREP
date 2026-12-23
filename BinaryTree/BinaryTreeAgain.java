package BinaryTree;
import java.util.*;


class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class BinaryTreeAgain {
    // Inorder Traversal: Left -> Root -> Right
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    public static List<Integer> preorderTraversal(TreeNode root){
        List<Integer> result = new ArrayList<>();
            preorder(root,result);
         return result;
    }

    private static void preorder(TreeNode root,List<Integer> result){
            if(root==null){
                return;
            }

            //root
            result.add(root.val);
            //left
            preorder(root.left,result);
            //right
            preorder(root.right,result);

    }


    private static void inorder(TreeNode root, List<Integer> result) {
        // Base condition
        if (root == null) {
            return;
        }

        // 1. Traverse Left
        inorder(root.left, result);

        // 2. Visit Root
        result.add(root.val);

        // 3. Traverse Right
        inorder(root.right, result);
    }

    public static void main(String[] args) {

        // Create Binary Tree from scratch
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
           root.right.right = new TreeNode(7);

        /*
                  1
                 / \
                2   3
               / \
              4   5
        */

        // Call Inorder Traversal
        // List<Integer> result = inorderTraversal(root);
                List<Integer> result = preorderTraversal(root);


        // Print result
        System.out.println("Inorder Traversal: " + result);
    }
}
