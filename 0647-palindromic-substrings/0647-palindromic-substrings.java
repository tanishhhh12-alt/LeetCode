class Solution {
    int [][] dp;
    public int countSubstrings(String s) {
        dp = new int[s.length()][s.length()];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        int count =0;
        for(int i =0;i<s.length();i++){
            for(int j =i;j<s.length();j++){
                if(check(s, i,j)){
                    count++;
                }
            }
        }
        return count;
    }

    public boolean check(String s,int i,int j){
        if(i>=j){
            return true;
        }
        if(dp[i][j] != -1){
            return dp[i][j] == 1;
        }
        if(s.charAt(i) == s.charAt(j)){
            boolean val =  check(s,i+1,j-1);
            if(val == true){
                dp[i][j] =1;
            }else{
                dp[i][j] =0;
            }
            return val;
        }
        dp[i][j] = 0;
        return false;
    }
}