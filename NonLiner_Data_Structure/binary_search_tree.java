package NonLiner_Data_Structure;

public class binary_search_tree {
    class Node {
        int data;
        Node left, right;
        Node(int value) {
            data = value;
            left = right = null;
        }	
    }
    Node root;
    void insert(int value) { // Insert value
        root = insertRec(root, value);
    }
    Node insertRec(Node root, int value) {
        if (root == null)
            return new Node(value);
        if (value < root.data)
            root.left = insertRec(root.left, value);
        else if (value > root.data)
            root.right = insertRec(root.right, value);
        return root;
    }
    // In-order traversal: Left -> Root -> Right
    void inOrder() {
        System.out.print("In-order: ");
        inOrderRec(root);
        System.out.println();
    }
    void inOrderRec(Node root) {
        if (root != null) {
            inOrderRec(root.left);
            System.out.print(root.data + " ");
            inOrderRec(root.right);
        }
    }
    void preOrder() {
        System.out.print("Pre-order: ");
        preOrderRec(root);
        System.out.println();
    }
    void preOrderRec(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preOrderRec(root.left);
            preOrderRec(root.right);
        }
    }
    void postOrder() {
        System.out.print("Post-order: ");
        postOrderRec(root);
        System.out.println();
    }
    void postOrderRec(Node root) {
        if (root != null) {
            postOrderRec(root.left);
            postOrderRec(root.right);
            System.out.print(root.data + " ");
        }
    }
    public static void main(String[] args) {
    	binary_search_tree tree = new binary_search_tree();
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
        tree.inOrder();    // Output: 20 30 40 50 60 70 80
        tree.preOrder();   // Output: 50 30 20 40 70 60 80
        tree.postOrder();  // Output: 20 40 30 60 80 70 50
    }

}