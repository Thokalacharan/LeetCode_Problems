class Solution {
    public int maxProfit(int[] prices) {

        

        // int maxprofit = 0;
        // int n = prices.length;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         int profit = prices[j]-prices[i];

        //         if(profit>maxprofit){
        //             maxprofit = profit;
        //         }
        //     }
        // }
        // return maxprofit;

        // int minprice = Integer.MAX_VALUE;

        // int maxprofit = 0;

        // for(int i=0;i<prices.length;i++){
            
        //     if(prices[i]<minprice){
        //         minprice = prices[i];
        //     }
        //     int profit = prices[i] - minprice;

        //     if(maxprofit<profit){
        //         maxprofit = profit;
        //     }
        // }
        // return maxprofit;

    // int minprice = Integer.MAX_VALUE;
    // int maxprofit = 0;

    // for(int i=0;i<prices.length;i++){

    //     if(prices[i]<minprice){
    //         minprice = prices[i];
    //     }
    //     int profit = prices[i] - minprice;
    //     if(profit>maxprofit){
    //         maxprofit = profit;
    //     }
    // }
    // return maxprofit;
    
        int minprice = Integer.MAX_VALUE;
        int max = 0;
        for(int price: prices){
            minprice= Math.min(minprice, price);
            int profit= price - minprice;
            max = Math.max(max, profit);
        }
        return max;
    }
}
    