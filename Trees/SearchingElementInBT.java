package Trees;
import java.util.Scanner;
public class SearchingElementInBT {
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

        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        sc.close();

        boolean res = search(root,target);
        
        if(res == true){
            System.out.println("Found");
        }else{
            System.out.println("Not Found");
        }
    }
    public static boolean search(TreeNode root, int target){
        if(root == null){
            return false;
        }
        
        if(root.val == target){
            return  true;
        }

        return search(root.left, target)||search(root.right, target);
    }
}
