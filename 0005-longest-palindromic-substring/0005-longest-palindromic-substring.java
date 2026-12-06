class Solution {
    int[][] dp;
    public String longestPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        dp = new int[s.length()][s.length()];

        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int max =0;
        int sp =0;
        for(int i =0;i<s.length();i++){
            for(int j =i;j<s.length();j++){
                if(solve(i,j,s)==true && j-i  +1>max){
                    max = j-i+1;
                    sp=i;
                }
            }
        }

        for(int i =sp;i<sp + max;i++){
            sb.append(s.charAt(i));
        }
        return sb.toString();
        

    }

    public Boolean solve(int i,int j,String s){
        if(i>=j){
            dp[i][j] =1;
            return true;
            
        }
        if(dp[i][j] != -1){
            return dp[i][j] == 1;
        }



        if(s.charAt(i) == s.charAt(j)){
           Boolean  val = solve(i+1,j-1,s);
           if(val){
            dp[i][j] =  1;
            return true;
           }else{
            dp[i][j] =0;
            return false;
           }
        }
        dp[i][j] = 0;
        return false;

    }

    
}