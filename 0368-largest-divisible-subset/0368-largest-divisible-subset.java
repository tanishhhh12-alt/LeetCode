class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int[] dp = new int[nums.length];
        int[] pi = new int[nums.length];
        List<Integer> ans = new ArrayList<>();
        
        Arrays.sort(nums);
        int li =0;

        Arrays.fill(dp,1);
        Arrays.fill(pi,-1);

        int max =1;
        for(int i =1;i<nums.length;i++){
            for(int j =0;j<i;j++){
                if(nums[i] % nums[j] == 0){
                   if (dp[i] <dp[j]+1){
                    dp[i] = dp[j]+1;
                    pi[i] = j;
                   }
                   if(max<dp[i]){
                        max = dp[i];
                        li = i;
                   }
                    
                }
            }
        }

        while(li != -1){
            ans.add(nums[li]);
            li = pi[li];
        }
        Collections.reverse(ans);
        return ans;
    }
}