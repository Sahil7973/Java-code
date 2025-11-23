public class arrayDSA1 {
    public static int BuyandSell(int prices[]){
        int buyprice = Integer.MAX_VALUE;
        int maxprofit = Integer.MIN_VALUE;
        for(int i=0; i<prices.length;i++){
            if(buyprice<prices[i]){
                int profit = prices[i]-buyprice;
                maxprofit = Math.max(maxprofit, profit);
            }else{
                buyprice = prices[i];
            }
        }
        // System.out.println(maxprofit);
        return maxprofit;
    }
    public static void main(String args[]){
        int prices[]={ 7,1,5,3,6,4};
        System.out.println(BuyandSell(prices));
    }
    
}
