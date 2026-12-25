class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int minimum;

        if(prices.length == 0) return  0;
        minimum = prices[0];

        for(int i=1; i< prices.length; i++){
            if(minimum > prices[i]){
                minimum = prices[i];
            }
            int profit = prices[i] - minimum;
            if(profit > maxProfit){
                maxProfit = profit;
            }
        }
        return maxProfit;
    }
}
