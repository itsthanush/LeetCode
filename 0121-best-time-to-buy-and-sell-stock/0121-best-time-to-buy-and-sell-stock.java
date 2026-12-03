class Solution {
    public int maxProfit(int[] prices) {
        
        int minprices=prices[0];
        int maxprofit=0;
        int profit=0;


        for(int i=1;i<prices.length;i++){
            if(prices[i]<minprices){
                minprices=prices[i];
            }

            profit=prices[i] - minprices;

            if(profit>maxprofit){
                maxprofit=profit;            }
        }

        return maxprofit;
    }
}