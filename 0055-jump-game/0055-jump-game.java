class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length == 1){
            return true;
        }
        int max =0;
        for(int i =0;i<nums.length;i++){
            if(i<=max){
                max = Math.max(max,i+nums[i]);
            }else{
                break;
            }
            if(max>=nums.length-1) return true;
        }
        return false;
    }
}