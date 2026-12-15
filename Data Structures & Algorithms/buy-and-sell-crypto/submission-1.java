class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = Integer.MIN_VALUE;
        int sell;
        for(int buy=0; buy<prices.length; buy++){
            sell = buy+1;
            while (sell < prices.length) {
                int p = prices[sell] - prices[buy];
                maxProfit = Math.max(maxProfit, p);
                sell++;
            }
        }
        if(maxProfit <0) return 0;
        return maxProfit;
    }

}