class Solution {
    public int atMostNGivenDigitSet(String[] digits, int n) {
        String str = String.valueOf(n);
        int[][][] dp = new int[str.length()][2][2];

        for(int[][] arr : dp){
            for(int[] row:arr){
                Arrays.fill(row,-1);
            }
        }
        return solve(0,true,false,str,digits,dp);
    }
    public int solve(int i,Boolean tight,Boolean started,String str,String[] digits,int[][][] dp ){
        if(i == str.length()){
            if(started){
                return 1;
            }

            return 0;
        }

        int t = tight ? 1:0;
        int  st = started ? 1:0;


        if(dp[i][t][st] != -1){
            return dp[i][t][st];
        }

        int up;
        if(tight){
            up = str.charAt(i) - '0';
        }else{
            up =9;
        }

        int ans =0;

        if(!started){
            ans+=solve(i+1,false,false,str,digits,dp);
        }

        for(String s:digits){
            int d = s.charAt(0) -'0';

            if(d>up){
                continue;
            }

            Boolean newtight = tight && (d==up);

            ans+=solve(i+1,newtight,true,str,digits,dp);
        }
        return dp[i][t][st] = ans;
    }
}