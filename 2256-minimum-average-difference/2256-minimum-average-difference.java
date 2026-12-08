class Solution {
    public int minimumAverageDifference(int[] nums) {
        long rs =0;
        long ls =0;
        for(int num : nums){
            rs+=num;
        }
        int n = nums.length;
        int bi=0;
        long mindiff = Integer.MAX_VALUE;

        for(int i =0;i<nums.length;i++){
            rs-=nums[i];
            ls+=nums[i];

            long la = ls/(i+1);
            long ra = 0;
            if(i != n-1){
                ra = rs/(n-i-1);
            }
            long diff = Math.abs(la-ra);
            if(diff<mindiff){
                mindiff = diff;
                bi =i;
            }

        }
        return bi;
    }
}