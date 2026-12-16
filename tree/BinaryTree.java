public class BinaryTree {
    private static class Node {
        int data;
        Node left;
        Node right;

        Node(int data, Node left, Node right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

    private Node root;

    public boolean isEmpty() {
        return root == null;
    }

    // Menambahkan data ke dalam tree
    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node current, int data) {
        if (current == null) {
            return new Node(data, null, null);
        }

        if (data < current.data) {
            current.left = insertRec(current.left, data);
        } else if (data > current.data) {
            current.right = insertRec(current.right, data);
        }
        return current;
    }

    // Mencari apakah suatu nilai ada di dalam tree
    public boolean search(int data) {
        return searchRec(root, data);
    }

    private boolean searchRec(Node current, int data) {
        if (current == null) {
            return false;
        }
        if (data == current.data) {
            return true;
        }
        return data < current.data
                ? searchRec(current.left, data)
                : searchRec(current.right, data);
    }

    // Traversal 1: Left -> Root -> Right (menghasilkan urutan terurut naik)
    public void printInorder() {
        if (isEmpty()) {
            System.out.println("Binary Tree kosong.");
            return;
        }
        System.out.print("Inorder   : ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node current) {
        if (current != null) {
            inorderRec(current.left);
            System.out.print(current.data + " ");
            inorderRec(current.right);
        }
    }

    // Traversal 2: Root -> Left -> Right
    public void printPreorder() {
        if (isEmpty()) {
            System.out.println("Binary Tree kosong.");
            return;
        }
        System.out.print("Preorder  : ");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node current) {
        if (current != null) {
            System.out.print(current.data + " ");
            preorderRec(current.left);
            preorderRec(current.right);
        }
    }

    // Traversal 3: Left -> Right -> Root
    public void printPostorder() {
        if (isEmpty()) {
            System.out.println("Binary Tree kosong.");
            return;
        }
        System.out.print("Postorder : ");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node current) {
        if (current != null) {
            postorderRec(current.left);
            postorderRec(current.right);
            System.out.print(current.data + " ");
        }
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        tree.printInorder();   // Output: Inorder   : 20 30 40 50 60 70 80
        tree.printPreorder();  // Output: Preorder  : 50 30 20 40 70 60 80
        tree.printPostorder(); // Output: Postorder : 20 40 30 60 80 70 50

        System.out.println("Cari 40: " + tree.search(40)); // true
        System.out.println("Cari 90: " + tree.search(90)); // false
    }
}