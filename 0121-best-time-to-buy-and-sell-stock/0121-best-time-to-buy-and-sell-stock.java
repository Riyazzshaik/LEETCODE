class Solution {
    public int maxProfit(int[] prices) {
    int minp=prices[0];
    int maxp=0;
    for(int i=1;i<prices.length;i++){
        if(prices[i]>minp){
            int profit=prices[i]-minp;
            maxp=Math.max(maxp,profit);
        }
        else{
            minp=prices[i];
        }
    }
    return maxp;
    }
}