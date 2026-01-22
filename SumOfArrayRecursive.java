public class Main {
    public static void main(String[] args) {

        int[] arr = {50, 30, 70, 20, 40, 60, 80};
        BST.Node root = null;

        for(int val:arr){
            root = BST.insert(root,val);
        }
        System.out.println("Inorder Traversal: ");
        BST.inorder(root);
        System.out.println();

        System.out.println("PreOrder Traversal: ");
        BST.preorder(root);
        System.out.println();

        System.out.println("Postorder Traversal");
        BST.postorder(root);
        System.out.println();
        int key = 60;
        System.out.println("Search " + key +": " + BST.search(root,key) );

        BST.delete(root,80);
        System.out.println("Inorder after deletion");
        BST.inorder(root);
        System.out.println();

        System.out.println("Minimum value: " + BST.findMin(root) );
        System.out.println("Maximum Value: " + BST.findMax(root));

        //COUNT
        System.out.println("Total Nodes:" + BST.countNodes(root));
        System.out.println("Leaf Nodes: " + BST.countLeafNodes(root));

        System.out.println("Tree Height: " + BST.height(root) );

    }
}