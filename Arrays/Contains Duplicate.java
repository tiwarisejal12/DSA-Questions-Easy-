import java.util.HashSet;

public class Solution{
 public static boolean containsDuplicate(int[] nums){
   HashSet <Integer> set=new HashSet<>();
      for(int num:nums){
        if(set.contains(num)){
          return true;
      }
        set.add(num);
}
   return false;
 }
  public static void main(String[] args){
    int[] nums={1 , 3 , 5 , 1 , 9};

    System.out.println("Duplicate element:" +containsDuplicate(nums));
    
  }
}
