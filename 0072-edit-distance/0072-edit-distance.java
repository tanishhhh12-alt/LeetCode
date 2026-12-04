class Solution {
    public int minDistance(String word1, String word2) {
      int m = word1.length();
      int n = word2.length();
      int[][] dp = new int[m+1][n+1];
      for(int[] row:dp){
        Arrays.fill(row,-1);
      }
      return solve(word1,word2,m,n,dp);
}

    public int solve(String word1, String word2,int i,int j, int[][] dp){
        if( i == 0){
            return j;
        }else if(j == 0){
            return i;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }

        if(word1.charAt(i-1) == word2.charAt(j-1)){
            return solve(word1,word2,i-1,j-1,dp);
        }
        int insert = 1 + solve(word1,word2,i,j-1,dp);
        int delete = 1 + solve(word1,word2,i-1,j,dp);
        int replace = 1 + solve(word1,word2,i-1,j-1,dp);

        return dp[i][j] = Math.min(insert,Math.min(replace,delete));
    }
}