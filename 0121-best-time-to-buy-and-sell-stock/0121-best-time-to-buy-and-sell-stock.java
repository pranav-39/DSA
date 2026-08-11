class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int i=0,j=1;
        while(j<prices.length){
                if(prices[i]<prices[j]){
                    int prof=prices[j]-prices[i];
                    max=Math.max(max,prof);
                }else if(prices[i]>=prices[j]){
                    i=j;
                }
                j++;
            }
        return max;
    }
}