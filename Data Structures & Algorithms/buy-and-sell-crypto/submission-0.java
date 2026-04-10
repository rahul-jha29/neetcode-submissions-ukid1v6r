class Solution {
    public int maxProfit(int[] prices) {
        int k = prices[0];
        int n = prices.length;
        int max=0;
        for(int i=1; i<n; i++){
            if(prices[i]<k){
             k = prices[i];
            }
            else max= Math.max(max,prices[i]-k);
            
        }
        return max;
    }
}
