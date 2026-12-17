package campusnav;

// simple binary search tree so building names can be searched fast
public class BuildingBST {

    class Node {
        String name;
        Node left, right;
        Node(String name) { this.name = name; }
    }

    Node root;

    public void insert(String name) {
        root = insertHelper(root, name);
    }

    private Node insertHelper(Node node, String name) {
        if (node == null) return new Node(name);

        int cmp = name.compareTo(node.name);
        if (cmp < 0) node.left = insertHelper(node.left, name);
        else if (cmp > 0) node.right = insertHelper(node.right, name);
        // if equal, name already exists, do nothing

        return node;
    }

    public boolean search(String name) {
        return searchHelper(root, name);
    }

    private boolean searchHelper(Node node, String name) {
        if (node == null) return false;
        int cmp = name.compareTo(node.name);
        if (cmp == 0) return true;
        else if (cmp < 0) return searchHelper(node.left, name);
        else return searchHelper(node.right, name);
    }
}
