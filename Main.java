package bst;

public class Main {
    public static void main(String[] args) {
        BST<Integer> tree = new BST<>();
        // Build the tree with the required shape
        int[] values = {45, 22, 77, 11, 30, 90, 15, 25, 88};
        for (int v : values) tree.insert(v);

        System.out.println("Preorder:");
        tree.preorder();
        System.out.println();

        System.out.println("Inorder:");
        tree.inorder();
        System.out.println();

        System.out.println("Postorder:");
        tree.postorder();
        System.out.println();

        System.out.println("isLeaf(15): " + tree.isLeaf(15));
        System.out.println("isLeaf(25): " + tree.isLeaf(25));
        System.out.println("isInternal(22): " + tree.isInternal(22));
        System.out.println("isInternal(77): " + tree.isInternal(77));

        System.out.println("Height: " + tree.height());
        System.out.println("Sum: " + tree.sum());
        System.out.println("Min: " + tree.findMin());
        System.out.println("Max: " + tree.findMax());
    }
}

