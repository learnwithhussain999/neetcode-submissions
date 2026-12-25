class Solution {
    public int maxProfit(int[] prices) {
         int minPrice=Integer.MAX_VALUE; // take a integer to store minum price
         int maxProfit=0;
         for(int price:prices){
            minPrice=Math.min(minPrice,price);
            int profit=price-minPrice;
            maxProfit=Math.max(maxProfit,profit);
         }

        return maxProfit;
    }
}
