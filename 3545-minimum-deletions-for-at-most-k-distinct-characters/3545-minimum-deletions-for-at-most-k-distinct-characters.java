class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> mp =new HashMap<>();

        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0) +1);
        }
        int d = mp.size();

        if(d<=k){
            return 0;
        }

        ArrayList<Integer> freq = new ArrayList<>();
        for(int x : mp.values()){
            freq.add(x);
        }

        Collections.sort(freq);
        int ans =0;
        int rem = d -k;

        for(int i =0;i<rem;i++){
            ans+=freq.get(i);
        }
        return ans;

    }
}