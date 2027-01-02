class Solution {
    public int maxProfit(int[] prices) {
        if(prices.length == 1)
            return 0;
        return getMaxProfit(prices, 1, prices[0], 0);
        
    }

    public int getMaxProfit(int[] a , int i, int buy, int maxProfit){
        if( i == a.length){
            return maxProfit;
        }
        if(buy > a[i]){
            buy = a[i];
        }else{
            if(a[i]-buy > maxProfit){
                maxProfit = a[i]-buy;
            }
        }
        return getMaxProfit(a, i+1, buy, maxProfit);
    }
}