### Approach: Single Pass
. Algorithm
1. Start with the first day's price and store it in minprices.
2. Initialize maxprofit = 0.
3. Traverse the array from index 1 to the end.
4. Compare the current price with minprices.
5. If the current price is smaller, update minprices.
6. Otherwise, calculate profit:
   profit = current price - minprices
7. If the calculated profit is greater than maxprofit, update maxprofit.
8. Return maxprofit

The solution uses a single traversal to find the maximum profit.

First, we initialize `minprices` with the first element and `maxprofit` with 0.

We iterate through the prices array and update the minimum price whenever a lower price is found. Otherwise, we calculate the profit by subtracting the minimum price from the current price.

If the calculated profit is greater than the current maximum profit, we update `maxprofit`.

Finally, we return the maximum profit.

**Time Complexity:** O(n)  
**Space Complexity:** O(1)
