 class Solution {
    public int maxProfit(int[] prices) {

        int buy = prices[0];
        int max = 0;
        int profit;

        for(int num : prices){

            profit = num - buy;

            if(profit < 0){
                buy = num;
            }

            if(profit > 0){
                max = max + profit;
                buy = num;
            }
        }

        return max;
    }
}