class Solution {
    
    final static int INT_MAX = (int)Math.pow(10,9);
    
    public int maxProfit(int[] prices) {
        int bought = INT_MAX;
        int ans = 0;

        for(int price : prices){
            bought = Math.min(price, bought);

            ans  = Math.max(ans, price - bought);
        }

        return ans;
    }
}
