class Solution {
    public int countDigitOne(int n) {
        String str = String.valueOf(n);
        int[][][] dp = new int[str.length()][2][str.length()+1];

        for(int[][] arr: dp){
            for(int[] row: arr){
                Arrays.fill(row,-1);
            }
        } 
        return solve(0,true,0,str,dp);

    }

    public int solve(int idx,Boolean tight ,int one_count,String str,int[][][] dp){


        if(idx == str.length()){
            return one_count;
        }
        int t = tight ? 1:0;
        if(dp[idx][t][one_count] != -1){
            return dp[idx][t][one_count];
        }
        int  ub = tight ? str.charAt(idx) -'0':9;
        int ans =0;
        for(int d =0;d<=ub;d++){
            boolean newtight = tight && (d == ub);
            int nc = one_count;
            if(d == 1) nc++;

            ans+=solve(idx+1,newtight,nc,str,dp);
        }
        return dp[idx][t][one_count] = ans;
    }
}