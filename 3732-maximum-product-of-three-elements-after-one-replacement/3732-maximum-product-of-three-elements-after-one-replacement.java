class Solution {
    public long maxProduct(int[] nums) {
        long a = 0;
        long b = 0;
        
        for(int i =0;i<nums.length;i++){
            int curr = Math.abs(nums[i]);
            if(curr>a){
                b=a;
                a=curr;
            }else if(curr>b){
                b =curr;
            }
    }
    return a * b * 100_000; 
    }
}