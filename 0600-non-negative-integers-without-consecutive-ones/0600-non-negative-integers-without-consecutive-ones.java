class Solution {
    public int findIntegers(int n) {
        String str = Integer.toBinaryString(n);
        int[][][] dp = new int[str.length()][2][2];
        for(int[][] arr : dp){
            for(int[] row: arr){
                Arrays.fill(row,-1);
            }
        }
        return solve(0,true,str,0,dp);
    }

    public int solve(int idx, Boolean tight,String str,int prev, int[][][] dp){
        if(idx == str.length()){
            return 1;
        }

        int up;
        int t;

        if(tight){
            t=1;
        }else{
            t=0;
        }

        if(tight){
            up = str.charAt(idx) - '0'; 
        }else{
            up =1;
        }

        if(dp[idx][t][prev] != -1){
            return dp[idx][t][prev];
        }
        int ans =0;

        for(int bit =0;bit<=up;bit++){
            if(prev == 1 && bit == 1)
                continue;

                 boolean newTight = false;

                    if (tight && bit == up) {
                        newTight = true;
                    }

            
            ans+=solve(idx+1,newTight,str,bit,dp);
        }
        return dp[idx][t][prev] = ans;
       
    }
}