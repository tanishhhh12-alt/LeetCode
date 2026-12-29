class Solution {
    public boolean canJump(int[] nums) {
        Boolean[] dp = new Boolean[nums.length+1];
        return solve(nums,0,dp);
    }

    public Boolean solve(int[] nums,int i,Boolean[] dp){
        if(i>=nums.length-1){
            return true;
        }
        if(dp[i] != null){
            return dp[i];
        }
        int maxjump = nums[i];

        for(int j =1;j<=maxjump;j++){
            if(solve(nums,i+j,dp)){
                return dp[i] = true;
            }
        }
        return dp[i] = false;
    }
}