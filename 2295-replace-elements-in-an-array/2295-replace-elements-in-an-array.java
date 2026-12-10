class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> mp= new HashMap<>();

        for(int i =0;i<nums.length;i++){
            int curr = nums[i];
            mp.put(curr,i);
        }

        for(int[] op : operations){
            int oldvalue = op[0];
            int newvalue = op[1];
            int idx = mp.get(oldvalue);
            nums[idx] = newvalue;
            mp.remove(oldvalue);
            mp.put(nums[idx],idx);
        }
        return nums;





    }
}