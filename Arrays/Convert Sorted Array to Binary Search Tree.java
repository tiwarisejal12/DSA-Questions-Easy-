import java.util.Arrays;

 class TreeNode{
     int val;
    TreeNode left;
  TreeNode right;

  TreeNode(){}
  TreeNode(int val){
    this.val=val;
  }
}
 class Solution{
public TreeNode sortedArrayToBST(int[] nums){
  int start=0;
  int end=nums.length-1;
  return buildtree(nums,start,end);
  }

      TreeNode buildtree(int[] nums , int start , int end){
            if(start>end){
                 return null;
            }
              int mid=(start+end)/2;

             TreeNode root=new TreeNode(nums[mid]);   
             root.left=buildtree(nums, start,mid-1);
             root.right=buildtree(nums,mid+1,end);
            return root;
       
       }

     public static void main(String[] args){
          int[] nums={1,2,5,0,8,6,4};
          Arrays.sort(nums);
          Solution obj=new Solution();
          TreeNode root = obj.sortedArrayToBST(nums);
          System.out.println(root.val);
          
          
          
     }
    
}
