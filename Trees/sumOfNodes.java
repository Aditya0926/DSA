package Trees;

public class sumOfNodes {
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

        int sum = sumNodes(root);
        System.out.println("Sum of Nodes : "+sum);
    }
    public static int sumNodes(TreeNode root){
        
        if(root == null){
            return 0;
        }
        int leftsum = sumNodes(root.left);
        int rightsum = sumNodes(root.right);
        return leftsum + rightsum + root.val ;
    }
}
