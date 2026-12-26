public class Solution{
public static int maxProfit(int[] prices){
            int minprices=prices[0];
            int maxprofit=0;

        for(int i=1; i<prices.length; i++){
          if(prices[i]<minprices){
                  minprices=prices[i];
          }
          else{
            int profit=prices[i]-minprices;
          
          if(profit>maxprofit){
                 maxprofit=profit;
          }
          }
        }return maxprofit;

}
  public static void main(String[] args){
    int[] prices={2,1,3,4,9};

    System.out.print("maxProfit :" +maxProfit(prices));
    
  }
}
