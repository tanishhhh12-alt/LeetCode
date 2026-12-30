class Solution {
    public int maxProfit(int[] prices) {
        int[][][] dp = new int[prices.length+1][2][3];
        for(int[][] arr : dp){
            for(int[] row:arr ){
                Arrays.fill(row,-1);
            }
        }
        return solve(prices,0,0,0,dp);
    }
    public int solve(int[] prices,int i,int buy,int most,int[][][] dp){
        if(i>=prices.length){
            return 0;
        }
        int buystock =0;
        
        int sellstock =0;

        if(dp[i][buy][most] !=-1){
            return dp[i][buy][most];
        }
        

        if(buy == 0 && most<2){
            buystock = solve(prices,i+1,1,most+ 1,dp) - prices[i];            
        }else if(buy == 1){
            sellstock = prices[i] + solve(prices,i+1,0,most,dp);
            
        }
         int notdoanything = solve(prices,i+1,buy,most,dp);

        return dp[i][buy][most] = Math.max(buystock,Math.max(sellstock,notdoanything));
    }
}