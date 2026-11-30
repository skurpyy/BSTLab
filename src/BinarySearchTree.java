public class BinarySearchTree {
    private static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    // Insert Method
    public void insert(int value) {
        root = insert(root, value);
    }

    // Insertion helper method
    private Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        }

        return node;
    }

    // Search/Contains Method
    public boolean contains(int value) {
        Node current = root;

        while (current != null) {
            if (value == current.value) {
                return true;
            } else if (value < current.value) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }

    // Inorder Traversal
    private void printInorder(Node x) {
        if (x != null) {
            printInorder(x.left);
            System.out.println(x.value);
            printInorder(x.right);
        }
    }

    public void printInorder() {
        printInorder(root);
    }

    // Deletion Method
    public void deletion(int value) {
        root = delete(root, value);
    }

    // Deletion helper method
    public Node delete(Node node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.value) {
            node.left = delete(node.left, value);
        } else if (value > node.value) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            } else {
                Node successor = findMin(node.right);
                node.value = successor.value;
                node.right = delete(node.right, successor.value);
            }
        }

        return node;
    }

    // Find minimum helper method
    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }
}