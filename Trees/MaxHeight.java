package Trees;

public class MaxHeight {
    public static class TreeNode{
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
        root.left.right =  new TreeNode(50);
        root.left.left.left = new TreeNode(60);

        int n = findMax(root);
        System.out.println("Height: "+n);
    }
    public static int findMax(TreeNode root){
        if(root == null){
            return 0;
        }
        int lh = findMax(root.left);
        int rh = findMax(root.right);

        return Math.max(lh, rh)+1;
    }
}
