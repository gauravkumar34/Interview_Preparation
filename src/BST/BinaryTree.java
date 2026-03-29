package BST;
import java.util.*;
// * Definition for a binary tree node.

public class BinaryTree {
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inOrderEleWithIndex = new HashMap<>();
        for(int i=0;i < inorder.length;i++){
            inOrderEleWithIndex.put(inorder[i],i);
        }
        return splitTree(preorder, inOrderEleWithIndex, 0,0, inorder.length-1);
    }

    public TreeNode splitTree(int[] preorder, Map<Integer,Integer>inOrderEleWithIndex,int rootIndex, int left, int right){
        TreeNode root = new TreeNode(preorder[rootIndex]);
        int mid = inOrderEleWithIndex.get(preorder[rootIndex]);
        if(mid > left){
            root.left = splitTree(preorder,inOrderEleWithIndex,rootIndex + 1,left,mid-1);
        }
        if(mid < right){
            root.right = splitTree(preorder,inOrderEleWithIndex,rootIndex + mid - left + 1,mid+1,right);
        }
        return root;
    }
}
