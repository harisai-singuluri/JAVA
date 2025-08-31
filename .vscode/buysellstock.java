public class buysellstock {
    public static int Buysellstock(int prices[]){
        int maxprofit = 0;
        int buyprice = Integer.MAX_VALUE;
        for(int i = 0;i<prices.length;i++){
            if(buyprice < prices[i]){
               int profit = prices[i] - buyprice;
            maxprofit = Math.max(maxprofit,profit);
        } else {
            buyprice = prices[i];
        }
        }
    return maxprofit;
}
public static void main(String[] args){
    int[] prices = {4,3,2,5,8,10};
    System.out.println(Buysellstock(prices));
}
}