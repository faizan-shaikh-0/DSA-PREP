package BinaryTree;
public class BinaryTree {

    // Node
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Create tree
    public static Node createTree() {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        root.right.left = new Node(8);
        root.left.right = new Node(9);
        return root;
    }

    // Preorder
    // Root -> Left -> Right
    public static void preorder(Node root) {

        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
         preorder(root.left);

        preorder(root.right); 
    }


    public static void levelOrder(Node root){
            if (root == null) {
            return;
        }
        
    }


    // Inorder
    // Left -> Root -> Right
    public static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(root.data + " ");

        inorder(root.right);
    }

    // Postorder
    // Left -> Right -> Root
    public static void postorder(Node root) {

        if (root == null) {
            return;
        }

        postorder(root.left);

        postorder(root.right);

        System.out.print(root.data + " ");
    }

    // Main
    public static void main(String[] args) {

        Node root = createTree();

        System.out.print("Preorder: ");
        preorder(root);

        System.out.println();

        System.out.print("Inorder: ");
        inorder(root);

        System.out.println();

        System.out.print("Postorder: ");
        postorder(root);
    }
}