package LinkedList;

class ANode {
    int data, height;
    ANode left, right;

    public ANode(int data) {
        this.data = data;
        this.height = 1; // Height of a new node is 1
        this.left = this.right = null;
    }
}

public class AVL {
    static ANode root;

    public static int height(ANode node) {
        return (node == null) ? 0 : node.height;
    }

    public static int getBalance(ANode node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

    // Right rotation (LL case)
    public static ANode rightRotate(ANode y) {
        ANode x = y.left;
        ANode T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x; // New root
    }

    // Left rotation (RR case)
    public static ANode leftRotate(ANode x) {
        ANode y = x.right;
        ANode T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y; // New root
    }

    public static ANode insertNode(ANode node, int data) {
        // 1. Perform normal BST insert
        if (node == null)
            return new ANode(data);

        if (data < node.data)
            node.left = insertNode(node.left, data);
        else if (data > node.data)
            node.right = insertNode(node.right, data);
        else
            return node; // Duplicate keys not allowed

        // 2. Update height
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // 3. Get balance factor
        int balance = getBalance(node);

        // 4. Balance the node if needed
        // Left Left Case
        if (balance > 1 && data < node.left.data)
            return rightRotate(node);

        // Right Right Case
        if (balance < -1 && data > node.right.data)
            return leftRotate(node);

        // Left Right Case
        if (balance > 1 && data > node.left.data) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && data < node.right.data) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node; // Unchanged node pointer
    }

    public static void insert(int data) {
        root = insertNode(root, data);
    }

    public static void preOrder(ANode node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    public static void main(String[] args) {
        insert(50);
        insert(30);
        insert(70);
        insert(20);
        insert(40);
        insert(60);
        insert(80);

        System.out.println("Preorder Traversal of AVL Tree:");
        preOrder(root);
    }
}
