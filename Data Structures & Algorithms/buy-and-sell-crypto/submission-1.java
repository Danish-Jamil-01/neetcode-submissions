class Solution {
    public int maxProfit(int[] prices) {
        int max = 0;
        int bp = Integer.MAX_VALUE;

        for(int  i =0; i<prices.length; i++)
        {
            if(prices[i] < bp)
            bp = Math.min(prices[i], bp);
            else if(bp < prices[i])
            max = Math.max(max, prices[i] - bp);
        }
        return max;
    }
}
