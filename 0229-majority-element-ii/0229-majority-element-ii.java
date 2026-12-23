class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> mp =new HashMap<>();

        for(int i =0;i<nums.length;i++){
            int curr = nums[i];
            mp.put(curr,mp.getOrDefault(curr,0) + 1);
        }

        for(int i =0;i<nums.length;i++){
            int curr = nums[i];
            if(!ans.contains(curr)){
            if(mp.get(curr) > nums.length/3){
                ans.add(curr);
            }
            }
        }
        return ans;
    }
}