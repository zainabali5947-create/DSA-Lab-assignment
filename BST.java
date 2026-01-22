public class BST {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            left = right = null;
        }
    }
    public static Node insert(Node root, int val){
        if (root == null){
            return new Node(val);
        }
        if (val < root.data)
            root.left = insert(root.left,val);
        else
            root.right = insert(root.right,val);
        return root;
    }
    public static void inorder(Node root){
        if(root == null)
            return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    public static void preorder(Node root){
        if(root == null)
            return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void postorder(Node root){
        if (root == null)
            return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
    static boolean search(Node root,int key){
        if(root == null)
            return false;
        if (root.data == key)
            return true;
        if (key < root.data)
            return search(root.left,key);
        else
            return search(root.right,key);
    }
    static int findMin(Node root){
        while(root.left != null)
            root = root.left;
        return root.data;
    }
    static int findMax(Node root){
        while(root.right != null)
            root = root.right;
        return root.data;
    }
    static int height(Node root){
        if(root == null)
            return 0;
        return 1 + Math.max(height(root.left),height(root.right));
    }
    static Node delete(Node root,int value){
        if (root == null)
            return null;
        if(value < root.data)
            root.left = delete(root.left,value);
        else if (value > root.data)
            root.right = delete(root.right,value);
        else{
            //No child
            if(root.left == null && root.right == null)
                return null;
            //one child
            if(root.left == null)
                return root.right;
            if(root.left == null)
                return root.right;
            //Two children
            int successorValue = findMin(root.right);
            root.data = successorValue;
            root.right = delete(root.right,successorValue);
        }
        return root;
    }
    static int countNodes(Node root){
        if (root == null)
            return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
    static int countLeafNodes(Node root){
        if (root == null)
            return 0;
        if (root.left == null && root.right == null)
            return 1;
        return countLeafNodes(root.left) + countLeafNodes(root.right);
    }
}