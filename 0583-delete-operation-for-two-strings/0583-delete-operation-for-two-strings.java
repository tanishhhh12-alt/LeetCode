class Solution {
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];

        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        int insertions = word1.length() - solve(word1,word2,0,0,dp);
        int deletions = word2.length() - solve(word1,word2,0,0,dp);

        return insertions + deletions;
    }

    public int solve(String word1, String word2,int i,int j, int[][] dp){
        if(i == word1.length() || j == word2.length()){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int take =0;
        if(word1.charAt(i) == word2.charAt(j)){
            take = 1 + solve(word1,word2,i+1,j+1,dp);
        }
        int skip = Math.max(solve(word1,word2,i,j+1,dp),solve(word1,word2,i+1,j,dp));

        return dp[i][j] = Math.max(take,skip);
    }
}