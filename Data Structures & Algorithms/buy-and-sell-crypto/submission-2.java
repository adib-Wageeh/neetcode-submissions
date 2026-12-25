class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int minimum = prices[0];

        for(int i=1; i< prices.length; i++){
            maxProfit= Math.max(maxProfit,prices[i]-minimum);
            minimum =Math.min(prices[i],minimum);
        }
        return maxProfit;
    }
}
