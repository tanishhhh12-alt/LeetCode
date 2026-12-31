class Solution {
    public boolean canCross(int[] stones) {
        if(stones[1] != 1) return false;
        Boolean[][] dp = new Boolean[stones.length+1][stones.length+1];
        return solve(stones,1,1,dp);
    }
    public Boolean solve(int[] stones,int i,int jump,Boolean[][] dp){
        if(i>=stones.length-1){
            return true;
        }
        if(dp[i][jump] != null){
            return dp[i][jump];
        }

        for(int j =i+1;j<stones.length;j++){
            int dist = stones[j] - stones[i];

            if(dist<jump-1){
                continue;
            }
            if(dist>jump +1){
                break;
            }

            if(solve(stones,j,dist,dp)){
                return true;
            }
        }
        return dp[i][jump] = false;
    }
}