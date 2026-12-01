class Solution {
    public int minPathSum(int[][] grid) {
        int[][] dp = new int[grid.length+1][grid[0].length];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        return solve(grid,0,0,dp);
    }

    public int solve(int[][] grid,int i,int j,int[][] dp){
        int m = grid.length, n = grid[0].length;
         if(i>=m || j >=n){
            return Integer.MAX_VALUE;
        }


        if(i == m -1 && j == n-1){
            return grid[i][j];
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }

       
        int right = solve(grid,i,j+1,dp);
        int left = solve(grid,i+1,j,dp);

        return dp[i][j] = grid[i][j] + Math.min(right, left);
    }
}