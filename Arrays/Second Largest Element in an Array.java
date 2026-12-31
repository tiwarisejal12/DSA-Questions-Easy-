class Solution{
  static int secondlargest(int[] arr){
    //Initially max variable
    int max=arr[0];
      // Initially second largest is minimum integer
    int second=int second = Integer.MIN_VALUE;
    //Travers array index starting from 1
    for(int i=1; i<arr.length; i++){
       // Check if current element is greater than largest
      if(arr[i]>max){
         // Previous largest becomes second largest
        second=max;
         // Update largest element
        max=arr[i];
      }
               // Check if current element is greater than second largest
        // and different from largest
      else if(arr[i]>second && arr[i]!=max){
        second=arr[i];
      }
    }
    return second;
  }
public static void main(String[] args){
  int[] arr={10, 20 , 30 , 50 , 45};
  int result=secondlargest(arr);
  System.out.println("Second Largest Element :" +result);
}
}
