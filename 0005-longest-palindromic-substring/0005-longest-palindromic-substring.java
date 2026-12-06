class Solution {
    public String longestPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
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
            return true;
        }

        if(s.charAt(i) == s.charAt(j)){
           return  solve(i+1,j-1,s);
        }
        return false;

    }

    
}