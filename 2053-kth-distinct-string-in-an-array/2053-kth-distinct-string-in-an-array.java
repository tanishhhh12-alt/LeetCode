class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> mp= new HashMap<>();

        for(int i=0;i<arr.length;i++){
            String ch = arr[i];
            mp.put(ch,mp.getOrDefault(ch,0)+1);
    }
    int f =0;

    for(int i =0;i<arr.length;i++){
        if(mp.get(arr[i]) ==1){
            f++;
        }
        if(f == k){
            return arr[i];
        }
    }
    return "";
    }

}