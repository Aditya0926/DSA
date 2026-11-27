package Trees;
public class DFS {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val=val;
            this.left=null;
            this.right=null;
        }
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(70);

        //PreOrder
        System.out.println("Preorder");
        preorder(root);
        //InOrder
        System.out.println("Inorder");
        inorder(root);
        //PostOrder
        System.out.println("Postoder");
        postorder(root);

    }

    //Learning Depth First Search
    public static void postorder(TreeNode root){
        if(root==null){
            return ;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.val);
    }
    public static void inorder(TreeNode root){
        if(root == null){
            return ;
        }
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }
    public static void preorder(TreeNode root){
        if(root == null){
            return ;
        }
        System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    }
}
