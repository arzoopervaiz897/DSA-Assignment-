public class Main {
    public static void main(String[] args) {

        BST bst = new BST();

        // Insert elements
        int[] elements = {50, 30, 70, 20, 40, 60, 80};
        for (int e : elements)
            bst.root = bst.insert(bst.root, e);

        // 1 Traversals
        System.out.print("Inorder traversal: ");
        bst.inorder(bst.root);
        System.out.println();

        System.out.print("Preorder traversal: ");
        bst.preorder(bst.root);
        System.out.println();

        System.out.print("Postorder traversal: ");
        bst.postorder(bst.root);
        System.out.println();

        // 2 Search 60
        int searchKey = 60;
        System.out.println("Search " + searchKey + ": " +
                (bst.search(bst.root, searchKey) ? "Found" : "Not Found"));

        // 3 Delete node 80
        bst.root = bst.delete(bst.root, 80);
        System.out.print("Inorder after deleting 80: ");
        bst.inorder(bst.root);
        System.out.println();

        // 4 Min and Max
        System.out.println("Minimum value: " + bst.findMin(bst.root));
        System.out.println("Maximum value: " + bst.findMax(bst.root));

        // 5 Count nodes
        System.out.println("Total nodes: " + bst.countNodes(bst.root));
        System.out.println("Leaf nodes: " + bst.countLeaves(bst.root));

        // Tree height
        System.out.println("Tree height: " + bst.height(bst.root));
    }
}
