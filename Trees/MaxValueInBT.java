package Trees;
public class MaxValueInBT{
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
        root.left.right = new TreeNode(50);
        root.right.left =  new TreeNode(60);
        root.right.right = new TreeNode(70);

        int x  = findMax(root);
        System.out.println("Largest Node: "+ x);
    }
    public static int findMax(TreeNode root){
        if(root == null){
            return Integer.MIN_VALUE;
        }
        int lm = findMax(root.left);
        int rm = findMax(root.right);

        return Math.max(root.val, Math.max(lm, rm));
    }
}