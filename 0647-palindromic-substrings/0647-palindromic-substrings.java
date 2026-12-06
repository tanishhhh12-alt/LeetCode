class Solution {
    boolean [][] dp;
    public int countSubstrings(String s) {
        dp = new boolean[s.length()][s.length()];
        int count =0;
      
        for(int l  =1;l<=s.length();l++ ){
            for(int i =0;i +l-1<s.length();i++){
            int j =i + l-1;

            if(i == j){
                dp[i][j] = true;
            }else if(i+1 == j){
                dp[i][j] = (s.charAt(i) == s.charAt(j));
            }else{
                dp[i][j] =((s.charAt(i) == s.charAt(j)) && dp[i+1][j-1]);
            }
            if(dp[i][j]){
                count++;
            }
        }
        }

        return count;


    }
}