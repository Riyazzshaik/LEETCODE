class Solution {
    public int maxProfit(int[] prices) {
    int minp=prices[0];
    int maxp=0;
    for(int i=1;i<prices.length;i++){
            
            maxp=Math.max(maxp,prices[i]-minp);
            minp=Math.min(minp,prices[i]);
        
    }
    return maxp;
    }
}