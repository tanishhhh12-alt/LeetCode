class Solution {
   int count;
    public int countSubstrings(String s) {
        count =0;
        for(int i =0;i<s.length();i++){
            check(i,i,s);
            check(i,i+1,s);
        }
        return count;
       

    }

    public void check(int i,int j,String s){
        while(i>=0 && j<s.length() && s.charAt(i) == s.charAt(j)){
            i--;
            j++;
            count++;
        }
    }
}